package com.aichat.app.gemapp.core.error;

import java.time.Instant;
import java.util.Map;

public record ApiError(
        String error,
        String message,
        Instant timestamp,
        Map<String, String> details) {

    public ApiError(String error, String message, Instant timestamp) {
        this(error, message, timestamp, null);
    }
}
