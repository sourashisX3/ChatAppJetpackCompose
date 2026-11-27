package com.aichat.app.gemapp.modules.auth.service;

import com.aichat.app.gemapp.modules.auth.entity.OtpPurpose;
import com.aichat.app.gemapp.modules.user.entity.IdentityType;

public interface OtpSender {

    void send(IdentityType type, String identifier, String code, OtpPurpose purpose);
}
