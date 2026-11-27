package com.aichat.app.gemapp.modules.user.dto;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.aichat.app.gemapp.modules.user.entity.IdentityType;
import com.aichat.app.gemapp.modules.user.entity.User;
import com.aichat.app.gemapp.modules.user.entity.UserIdentity;
import com.aichat.app.gemapp.modules.user.entity.UserRole;
import com.aichat.app.gemapp.modules.user.entity.UserStatus;

import jakarta.validation.constraints.Size;

public final class UserDtos {

    private UserDtos() {
    }

    public record IdentityResponse(
            UUID id,
            IdentityType type,
            String identifier,
            Instant verifiedAt,
            Instant createdAt) {

        public static IdentityResponse from(UserIdentity identity) {
            return new IdentityResponse(
                    identity.getId(),
                    identity.getType(),
                    identity.getIdentifier(),
                    identity.getVerifiedAt(),
                    identity.getCreatedAt());
        }
    }

    public record UserResponse(
            UUID id,
            String displayName,
            UserRole role,
            UserStatus status,
            Instant createdAt,
            List<IdentityResponse> identities) {

        public static UserResponse from(User user, List<UserIdentity> identities) {
            return new UserResponse(
                    user.getId(),
                    user.getDisplayName(),
                    user.getRole(),
                    user.getStatus(),
                    user.getCreatedAt(),
                    identities.stream().map(IdentityResponse::from).toList());
        }
    }

    public record UpdateProfileRequest(@Size(max = 100) String displayName) {
    }

    public static UserResponse from(User user, List<UserIdentity> identities) {
        return UserResponse.from(user, identities);
    }
}
