package com.aichat.app.gemapp.modules.auth.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Clock;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;
import java.util.UUID;

import com.aichat.app.gemapp.modules.auth.entity.RefreshToken;
import com.aichat.app.gemapp.modules.auth.repository.RefreshTokenRepository;
import com.aichat.app.gemapp.core.config.JwtProperties;
import com.aichat.app.gemapp.core.error.ApiException;
import com.aichat.app.gemapp.core.security.JwtService;
import com.aichat.app.gemapp.modules.user.entity.User;
import com.aichat.app.gemapp.modules.user.entity.UserStatus;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;
    private final JwtProperties jwtProperties;
    private final SecureRandom secureRandom;
    private final Clock clock;

    public TokenService(RefreshTokenRepository refreshTokenRepository,
                        JwtService jwtService,
                        JwtProperties jwtProperties,
                        SecureRandom secureRandom,
                        Clock clock) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.jwtService = jwtService;
        this.jwtProperties = jwtProperties;
        this.secureRandom = secureRandom;
        this.clock = clock;
    }

    @Transactional
    public TokenPair issueTokens(User user) {
        Instant now = clock.instant();
        String rawRefreshToken = generateRefreshToken();

        RefreshToken refreshToken = new RefreshToken(
                user,
                sha256(rawRefreshToken),
                UUID.randomUUID(),
                now.plus(jwtProperties.refreshTokenTtl()));
        refreshTokenRepository.save(refreshToken);

        return new TokenPair(
                jwtService.generateAccessToken(user),
                rawRefreshToken,
                jwtService.accessTokenTtlSeconds(),
                user);
    }

    @Transactional(noRollbackFor = ApiException.class)
    public TokenPair rotate(String rawRefreshToken) {
        Instant now = clock.instant();
        RefreshToken current = refreshTokenRepository.findByTokenHash(sha256(rawRefreshToken))
                .orElseThrow(() -> ApiException.unauthorized("Invalid refresh token"));

        if (current.getRevokedAt() != null) {
            refreshTokenRepository.revokeFamily(current.getFamilyId(), now);
            throw ApiException.unauthorized("Refresh token has been revoked");
        }

        if (current.getExpiresAt().isBefore(now)) {
            current.setRevokedAt(now);
            throw ApiException.unauthorized("Refresh token has expired");
        }

        User user = current.getUser();
        if (user.getStatus() != UserStatus.ACTIVE) {
            refreshTokenRepository.revokeFamily(current.getFamilyId(), now);
            throw ApiException.forbidden("Account is disabled");
        }

        String rawNextToken = generateRefreshToken();
        RefreshToken next = new RefreshToken(
                user,
                sha256(rawNextToken),
                current.getFamilyId(),
                now.plus(jwtProperties.refreshTokenTtl()));
        refreshTokenRepository.save(next);

        current.setRevokedAt(now);
        current.setReplacedBy(next.getId());
        refreshTokenRepository.save(current);

        return new TokenPair(
                jwtService.generateAccessToken(user),
                rawNextToken,
                jwtService.accessTokenTtlSeconds(),
                user);
    }

    @Transactional
    public void revoke(String rawRefreshToken) {
        refreshTokenRepository.findByTokenHash(sha256(rawRefreshToken))
                .filter(token -> token.getRevokedAt() == null)
                .ifPresent(token -> token.setRevokedAt(clock.instant()));
    }

    @Transactional
    public void revokeAllForUser(UUID userId) {
        refreshTokenRepository.revokeAllForUser(userId, clock.instant());
    }

    private String generateRefreshToken() {
        byte[] bytes = new byte[32];
        secureRandom.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    private String sha256(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(digest.digest(value.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException("SHA-256 is not available", exception);
        }
    }

    public record TokenPair(String accessToken, String refreshToken, long expiresInSeconds, User user) {
    }
}
