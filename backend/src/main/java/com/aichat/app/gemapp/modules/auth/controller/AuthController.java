package com.aichat.app.gemapp.modules.auth.controller;

import java.util.UUID;

import com.aichat.app.gemapp.modules.auth.dto.AuthDtos;
import com.aichat.app.gemapp.modules.auth.service.AuthService;
import com.aichat.app.gemapp.core.security.AuthPrincipal;
import com.aichat.app.gemapp.modules.user.dto.UserDtos;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/otp/request")
    public AuthDtos.OtpChallengeResponse requestOtp(
            @Valid @RequestBody AuthDtos.OtpRequestRequest request,
            HttpServletRequest httpRequest,
            Authentication authentication) {
        UUID currentUserId = authentication != null
                && authentication.getPrincipal() instanceof AuthPrincipal principal
                ? principal.userId()
                : null;
        return authService.requestOtp(request, clientIp(httpRequest), currentUserId);
    }

    @PostMapping("/otp/verify")
    public AuthDtos.AuthResponse verifyOtp(@Valid @RequestBody AuthDtos.VerifyOtpRequest request) {
        return authService.verifyOtp(request);
    }

    @PostMapping("/refresh")
    public AuthDtos.AuthResponse refresh(@Valid @RequestBody AuthDtos.RefreshTokenRequest request) {
        return authService.refresh(request);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@Valid @RequestBody AuthDtos.RefreshTokenRequest request) {
        authService.logout(request);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/logout-all")
    public ResponseEntity<Void> logoutAll(@AuthenticationPrincipal AuthPrincipal principal) {
        authService.logoutAll(principal.userId());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/identities/link")
    public UserDtos.UserResponse linkIdentity(
            @AuthenticationPrincipal AuthPrincipal principal,
            @Valid @RequestBody AuthDtos.LinkIdentityRequest request) {
        return authService.linkIdentity(principal.userId(), request);
    }

    private String clientIp(HttpServletRequest request) {
        String forwardedFor = request.getHeader("X-Forwarded-For");
        if (forwardedFor != null && !forwardedFor.isBlank()) {
            return forwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
