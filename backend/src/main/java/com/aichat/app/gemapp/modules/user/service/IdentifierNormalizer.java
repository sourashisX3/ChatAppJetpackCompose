package com.aichat.app.gemapp.modules.user.service;

import java.util.Locale;
import java.util.regex.Pattern;

import com.aichat.app.gemapp.core.config.AuthProperties;
import com.aichat.app.gemapp.core.error.ApiException;
import com.aichat.app.gemapp.modules.user.entity.IdentityType;

import com.google.i18n.phonenumbers.NumberParseException;
import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber.PhoneNumber;

import org.springframework.stereotype.Service;

@Service
public class IdentifierNormalizer {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    private final PhoneNumberUtil phoneNumberUtil = PhoneNumberUtil.getInstance();
    private final AuthProperties authProperties;

    public IdentifierNormalizer(AuthProperties authProperties) {
        this.authProperties = authProperties;
    }

    public String normalize(IdentityType type, String rawIdentifier) {
        return switch (type) {
            case EMAIL -> normalizeEmail(rawIdentifier);
            case PHONE -> normalizePhone(rawIdentifier);
        };
    }

    public String normalizeEmail(String rawEmail) {
        if (rawEmail == null || rawEmail.isBlank()) {
            throw ApiException.badRequest("Email is required");
        }
        String email = rawEmail.trim().toLowerCase(Locale.ROOT);
        if (email.length() > 254 || !EMAIL_PATTERN.matcher(email).matches()) {
            throw ApiException.badRequest("Invalid email address");
        }
        return email;
    }

    public String normalizePhone(String rawPhone) {
        if (rawPhone == null || rawPhone.isBlank()) {
            throw ApiException.badRequest("Phone number is required");
        }

        String region = authProperties.defaultPhoneRegion();
        if (region == null || region.isBlank()) {
            region = "BD";
        }

        try {
            PhoneNumber phoneNumber = phoneNumberUtil.parse(rawPhone.trim(), region);
            if (!phoneNumberUtil.isValidNumber(phoneNumber)) {
                throw ApiException.badRequest("Invalid phone number");
            }
            return phoneNumberUtil.format(phoneNumber, PhoneNumberUtil.PhoneNumberFormat.E164);
        } catch (NumberParseException exception) {
            throw ApiException.badRequest("Invalid phone number");
        }
    }
}
