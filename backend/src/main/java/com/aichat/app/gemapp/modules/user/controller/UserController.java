package com.aichat.app.gemapp.modules.user.controller;

import java.util.List;

import com.aichat.app.gemapp.core.security.AuthPrincipal;
import com.aichat.app.gemapp.modules.user.dto.UserDtos;
import com.aichat.app.gemapp.modules.user.entity.User;
import com.aichat.app.gemapp.modules.user.mappers.UserMapper;
import com.aichat.app.gemapp.modules.user.service.UserService;

import jakarta.validation.Valid;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    public UserController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @GetMapping("/me")
    public UserDtos.UserResponse me(@AuthenticationPrincipal AuthPrincipal principal) {
        User user = userService.getById(principal.userId());
        return userMapper.toResponse(user, userService.listIdentities(principal.userId()));
    }

    @PatchMapping("/me")
    public UserDtos.UserResponse updateMe(
            @AuthenticationPrincipal AuthPrincipal principal,
            @Valid @RequestBody UserDtos.UpdateProfileRequest request) {
        User user = userService.updateDisplayName(principal.userId(), request.displayName());
        return userMapper.toResponse(user, userService.listIdentities(principal.userId()));
    }

    @GetMapping("/me/identities")
    public List<UserDtos.IdentityResponse> identities(
            @AuthenticationPrincipal AuthPrincipal principal) {
        return userService.listIdentities(principal.userId())
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }
}
