package com.aichat.app.gemapp.modules.user.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.aichat.app.gemapp.modules.user.entity.IdentityType;
import com.aichat.app.gemapp.modules.user.entity.User;
import com.aichat.app.gemapp.modules.user.entity.UserIdentity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserIdentityRepository extends JpaRepository<UserIdentity, UUID> {

    Optional<UserIdentity> findByTypeAndIdentifier(IdentityType type, String identifier);

    boolean existsByTypeAndIdentifier(IdentityType type, String identifier);

    List<UserIdentity> findAllByUserId(UUID userId);

    @Query("""
            select ui.user
            from UserIdentity ui
            where ui.type = :type and ui.identifier = :identifier
            """)
    Optional<User> findUserByTypeAndIdentifier(@Param("type") IdentityType type,
                                               @Param("identifier") String identifier);
}
