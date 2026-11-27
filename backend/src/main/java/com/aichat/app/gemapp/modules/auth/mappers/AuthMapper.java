package com.aichat.app.gemapp.modules.auth.mappers;

import java.util.List;

import com.aichat.app.gemapp.modules.auth.dto.AuthDtos;
import com.aichat.app.gemapp.modules.auth.service.TokenService;
import com.aichat.app.gemapp.modules.user.dto.UserDtos;
import com.aichat.app.gemapp.modules.user.entity.User;
import com.aichat.app.gemapp.modules.user.entity.UserIdentity;
import com.aichat.app.gemapp.modules.user.mappers.UserMapper;

import org.springframework.stereotype.Component;

@Component
public class AuthMapper {

    private final UserMapper userMapper;

    public AuthMapper(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public AuthDtos.AuthResponse toResponse(TokenService.TokenPair tokens, List<UserIdentity> identities) {
        return new AuthDtos.AuthResponse(
                tokens.accessToken(),
                tokens.refreshToken(),
                "Bearer",
                tokens.expiresInSeconds(),
                userMapper.toResponse(tokens.user(), identities));
    }

    public UserDtos.UserResponse toUserResponse(User user, List<UserIdentity> identities) {
        return userMapper.toResponse(user, identities);
    }
}
