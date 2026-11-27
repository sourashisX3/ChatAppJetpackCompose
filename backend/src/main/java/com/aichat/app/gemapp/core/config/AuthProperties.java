package com.aichat.app.gemapp.core.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.auth")
public record AuthProperties(String defaultPhoneRegion) {
}
