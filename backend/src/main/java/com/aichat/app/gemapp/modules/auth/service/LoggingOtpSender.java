package com.aichat.app.gemapp.modules.auth.service;

import com.aichat.app.gemapp.modules.auth.entity.OtpPurpose;
import com.aichat.app.gemapp.modules.user.entity.IdentityType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LoggingOtpSender implements OtpSender {

    private static final Logger log = LoggerFactory.getLogger(LoggingOtpSender.class);

    @Override
    public void send(IdentityType type, String identifier, String code, OtpPurpose purpose) {
        log.info("OTP [{}] for {} {}: {}", purpose, type, identifier, code);
    }
}
