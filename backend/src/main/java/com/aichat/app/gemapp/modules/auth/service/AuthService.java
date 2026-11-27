package com.aichat.app.gemapp.modules.auth.service;

import java.util.List;
import java.util.UUID;

import com.aichat.app.gemapp.modules.auth.dto.AuthDtos;
import com.aichat.app.gemapp.modules.auth.mappers.AuthMapper;
import com.aichat.app.gemapp.core.config.OtpProperties;
import com.aichat.app.gemapp.modules.auth.entity.OtpPurpose;
import com.aichat.app.gemapp.core.error.ApiException;
import com.aichat.app.gemapp.modules.user.dto.UserDtos;
import com.aichat.app.gemapp.modules.user.entity.User;
import com.aichat.app.gemapp.modules.user.entity.UserIdentity;
import com.aichat.app.gemapp.modules.user.service.IdentifierNormalizer;
import com.aichat.app.gemapp.modules.user.service.UserService;

import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final IdentifierNormalizer identifierNormalizer;
    private final OtpService otpService;
    private final OtpProperties otpProperties;
    private final UserService userService;
    private final TokenService tokenService;
    private final AuthMapper authMapper;

    public AuthService(IdentifierNormalizer identifierNormalizer,
                       OtpService otpService,
                       OtpProperties otpProperties,
                       UserService userService,
                       TokenService tokenService,
                       AuthMapper authMapper) {
        this.identifierNormalizer = identifierNormalizer;
        this.otpService = otpService;
        this.otpProperties = otpProperties;
        this.userService = userService;
        this.tokenService = tokenService;
        this.authMapper = authMapper;
    }

    public AuthDtos.OtpChallengeResponse requestOtp(AuthDtos.OtpRequestRequest request,
                                                    String requestIp,
                                                    UUID currentUserId) {
        OtpPurpose purpose = request.purpose() == null ? OtpPurpose.LOGIN : request.purpose();
        if (purpose == OtpPurpose.LINK_IDENTITY && currentUserId == null) {
            throw ApiException.unauthorized("Authentication required to link an identity");
        }

        String identifier = identifierNormalizer.normalize(request.type(), request.identifier());
        OtpService.OtpChallenge challenge = otpService.request(
                request.type(), identifier, purpose, requestIp);

        String devCode = otpProperties.exposeCode() ? challenge.code() : null;
        return new AuthDtos.OtpChallengeResponse(
                request.type(), identifier, challenge.expiresInSeconds(), devCode);
    }

    public AuthDtos.AuthResponse verifyOtp(AuthDtos.VerifyOtpRequest request) {
        String identifier = identifierNormalizer.normalize(request.type(), request.identifier());
        otpService.verify(request.type(), identifier, OtpPurpose.LOGIN, request.code());

        User user = userService.findOrCreateByIdentity(
                request.type(), identifier, request.displayName());
        return toAuthResponse(tokenService.issueTokens(user));
    }

    public AuthDtos.AuthResponse refresh(AuthDtos.RefreshTokenRequest request) {
        return toAuthResponse(tokenService.rotate(request.refreshToken()));
    }

    public void logout(AuthDtos.RefreshTokenRequest request) {
        tokenService.revoke(request.refreshToken());
    }

    public void logoutAll(UUID userId) {
        userService.incrementTokenVersion(userId);
        tokenService.revokeAllForUser(userId);
    }

    public UserDtos.UserResponse linkIdentity(UUID userId, AuthDtos.LinkIdentityRequest request) {
        String identifier = identifierNormalizer.normalize(request.type(), request.identifier());
        otpService.verify(request.type(), identifier, OtpPurpose.LINK_IDENTITY, request.code());

        userService.linkIdentity(userId, request.type(), identifier);
        User user = userService.getById(userId);
        return authMapper.toUserResponse(user, userService.listIdentities(userId));
    }

    private AuthDtos.AuthResponse toAuthResponse(TokenService.TokenPair tokens) {
        User user = tokens.user();
        List<UserIdentity> identities = userService.listIdentities(user.getId());
        return authMapper.toResponse(tokens, identities);
    }
}
