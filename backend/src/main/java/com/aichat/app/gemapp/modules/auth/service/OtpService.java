package com.aichat.app.gemapp.modules.auth.service;

import java.security.SecureRandom;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;

import com.aichat.app.gemapp.core.config.OtpProperties;
import com.aichat.app.gemapp.modules.auth.entity.OtpPurpose;
import com.aichat.app.gemapp.modules.auth.entity.OtpRequest;
import com.aichat.app.gemapp.modules.auth.service.OtpSender;
import com.aichat.app.gemapp.modules.auth.repository.OtpRequestRepository;
import com.aichat.app.gemapp.core.error.ApiException;
import com.aichat.app.gemapp.modules.user.entity.IdentityType;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OtpService {

    private final OtpRequestRepository otpRequestRepository;
    private final OtpSender otpSender;
    private final PasswordEncoder passwordEncoder;
    private final OtpProperties properties;
    private final SecureRandom secureRandom;
    private final Clock clock;

    public OtpService(OtpRequestRepository otpRequestRepository,
                      OtpSender otpSender,
                      PasswordEncoder passwordEncoder,
                      OtpProperties properties,
                      SecureRandom secureRandom,
                      Clock clock) {
        this.otpRequestRepository = otpRequestRepository;
        this.otpSender = otpSender;
        this.passwordEncoder = passwordEncoder;
        this.properties = properties;
        this.secureRandom = secureRandom;
        this.clock = clock;
    }

    @Transactional
    public OtpChallenge request(IdentityType type, String identifier, OtpPurpose purpose, String requestIp) {
        Instant now = clock.instant();

        otpRequestRepository.findTopByTypeAndIdentifierOrderByCreatedAtDesc(type, identifier)
                .filter(last -> last.getCreatedAt().isAfter(now.minus(properties.resendCooldown())))
                .ifPresent(last -> {
                    throw ApiException.tooManyRequests("Please wait before requesting another code");
                });

        long identifierCount = otpRequestRepository.countByTypeAndIdentifierAndCreatedAtAfter(
                type, identifier, now.minus(Duration.ofHours(1)));
        if (identifierCount >= properties.maxPerHourPerIdentifier()) {
            throw ApiException.tooManyRequests("Too many codes requested for this identity");
        }

        if (requestIp != null && !requestIp.isBlank()) {
            long ipCount = otpRequestRepository.countByRequestIpAndCreatedAtAfter(
                    requestIp, now.minus(Duration.ofHours(1)));
            if (ipCount >= properties.maxPerHourPerIp()) {
                throw ApiException.tooManyRequests("Too many codes requested from this address");
            }
        }

        String code = generateCode(properties.length());
        OtpRequest otpRequest = new OtpRequest(
                type,
                identifier,
                passwordEncoder.encode(code),
                purpose,
                properties.maxAttempts(),
                requestIp,
                now.plus(properties.ttl()));
        otpRequestRepository.save(otpRequest);
        otpSender.send(type, identifier, code, purpose);

        return new OtpChallenge(identifier, code, properties.ttl().toSeconds());
    }

    @Transactional(noRollbackFor = ApiException.class)
    public void verify(IdentityType type, String identifier, OtpPurpose purpose, String code) {
        Instant now = clock.instant();

        OtpRequest otpRequest = otpRequestRepository
                .findTopByTypeAndIdentifierAndPurposeAndConsumedAtIsNullOrderByCreatedAtDesc(
                        type, identifier, purpose)
                .orElseThrow(() -> ApiException.badRequest("Invalid or expired verification code"));

        if (otpRequest.getExpiresAt().isBefore(now)) {
            throw ApiException.badRequest("Invalid or expired verification code");
        }

        if (otpRequest.getAttempts() >= otpRequest.getMaxAttempts()) {
            throw ApiException.tooManyRequests("Too many verification attempts. Request a new code.");
        }

        otpRequest.setAttempts(otpRequest.getAttempts() + 1);
        if (code == null || !passwordEncoder.matches(code, otpRequest.getCodeHash())) {
            otpRequestRepository.save(otpRequest);
            throw ApiException.badRequest("Invalid or expired verification code");
        }

        otpRequest.setConsumedAt(now);
        otpRequestRepository.save(otpRequest);
    }

    private String generateCode(int length) {
        int bound = (int) Math.pow(10, length);
        return String.format("%0" + length + "d", secureRandom.nextInt(bound));
    }

    public record OtpChallenge(String identifier, String code, long expiresInSeconds) {
    }
}
