package com.aichat.app.gemapp.core.config;

import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.otp")
public record OtpProperties(
        Duration ttl,
        int length,
        int maxAttempts,
        Duration resendCooldown,
        int maxPerHourPerIdentifier,
        int maxPerHourPerIp,
        boolean exposeCode) {
}
