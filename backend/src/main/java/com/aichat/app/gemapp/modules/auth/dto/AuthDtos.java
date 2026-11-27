package com.aichat.app.gemapp.modules.auth.dto;

import com.aichat.app.gemapp.modules.auth.entity.OtpPurpose;
import com.aichat.app.gemapp.modules.user.dto.UserDtos;
import com.aichat.app.gemapp.modules.user.entity.IdentityType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public final class AuthDtos {

    private AuthDtos() {
    }

    public record OtpRequestRequest(
            @NotNull IdentityType type,
            @NotBlank @Size(max = 255) String identifier,
            OtpPurpose purpose) {
    }

    public record OtpChallengeResponse(
            IdentityType type,
            String identifier,
            long expiresInSeconds,
            String devCode) {
    }

    public record VerifyOtpRequest(
            @NotNull IdentityType type,
            @NotBlank @Size(max = 255) String identifier,
            @NotBlank @Size(min = 4, max = 10) String code,
            @Size(max = 100) String displayName) {
    }

    public record RefreshTokenRequest(@NotBlank String refreshToken) {
    }

    public record LinkIdentityRequest(
            @NotNull IdentityType type,
            @NotBlank @Size(max = 255) String identifier,
            @NotBlank @Size(min = 4, max = 10) String code) {
    }

    public record AuthResponse(
            String accessToken,
            String refreshToken,
            String tokenType,
            long expiresIn,
            UserDtos.UserResponse user) {
    }
}
