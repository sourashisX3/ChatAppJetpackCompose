package com.aichat.app.gemapp.modules.auth.repository;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import com.aichat.app.gemapp.modules.auth.entity.OtpPurpose;
import com.aichat.app.gemapp.modules.auth.entity.OtpRequest;
import com.aichat.app.gemapp.modules.user.entity.IdentityType;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OtpRequestRepository extends JpaRepository<OtpRequest, UUID> {

    Optional<OtpRequest> findTopByTypeAndIdentifierOrderByCreatedAtDesc(IdentityType type, String identifier);

    Optional<OtpRequest> findTopByTypeAndIdentifierAndPurposeAndConsumedAtIsNullOrderByCreatedAtDesc(
            IdentityType type, String identifier, OtpPurpose purpose);

    long countByTypeAndIdentifierAndCreatedAtAfter(IdentityType type, String identifier, Instant after);

    long countByRequestIpAndCreatedAtAfter(String requestIp, Instant after);
}
