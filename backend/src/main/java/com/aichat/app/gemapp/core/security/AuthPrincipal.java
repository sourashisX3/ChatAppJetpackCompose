package com.aichat.app.gemapp.core.security;

import java.security.Principal;
import java.util.UUID;

import com.aichat.app.gemapp.modules.user.entity.UserRole;

public record AuthPrincipal(UUID userId, UserRole role, int tokenVersion) implements Principal {

    @Override
    public String getName() {
        return userId.toString();
    }
}
