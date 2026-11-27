package com.aichat.app.gemapp.modules.auth.entity;

import java.time.Instant;
import java.util.UUID;

import com.aichat.app.gemapp.modules.user.entity.IdentityType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "otp_requests",
        indexes = {
                @Index(name = "idx_otp_identifier_created", columnList = "type, identifier, created_at"),
                @Index(name = "idx_otp_ip_created", columnList = "request_ip, created_at")
        })
@Getter
@Setter
@NoArgsConstructor
public class OtpRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private IdentityType type;

    @Column(nullable = false, length = 255)
    private String identifier;

    @Column(name = "code_hash", nullable = false, length = 100)
    private String codeHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private OtpPurpose purpose;

    @Column(nullable = false)
    private int attempts = 0;

    @Column(name = "max_attempts", nullable = false)
    private int maxAttempts = 5;

    @Column(name = "request_ip", length = 45)
    private String requestIp;

    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;

    @Column(name = "consumed_at")
    private Instant consumedAt;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public OtpRequest(IdentityType type, String identifier, String codeHash, OtpPurpose purpose,
                      int maxAttempts, String requestIp, Instant expiresAt) {
        this.type = type;
        this.identifier = identifier;
        this.codeHash = codeHash;
        this.purpose = purpose;
        this.maxAttempts = maxAttempts;
        this.requestIp = requestIp;
        this.expiresAt = expiresAt;
    }
}
