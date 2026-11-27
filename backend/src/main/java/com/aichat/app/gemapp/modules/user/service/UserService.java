package com.aichat.app.gemapp.modules.user.service;

import java.time.Clock;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.aichat.app.gemapp.core.error.ApiException;
import com.aichat.app.gemapp.modules.user.entity.IdentityType;
import com.aichat.app.gemapp.modules.user.entity.User;
import com.aichat.app.gemapp.modules.user.entity.UserIdentity;
import com.aichat.app.gemapp.modules.user.repository.UserIdentityRepository;
import com.aichat.app.gemapp.modules.user.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserIdentityRepository userIdentityRepository;
    private final Clock clock;

    public UserService(UserRepository userRepository,
                       UserIdentityRepository userIdentityRepository,
                       Clock clock) {
        this.userRepository = userRepository;
        this.userIdentityRepository = userIdentityRepository;
        this.clock = clock;
    }

    @Transactional
    public User findOrCreateByIdentity(IdentityType type, String identifier, String displayName) {
        Optional<User> existing = userIdentityRepository.findUserByTypeAndIdentifier(type, identifier);
        if (existing.isPresent()) {
            return existing.get();
        }

        User user = userRepository.save(new User(resolveDisplayName(displayName, identifier)));
        userIdentityRepository.saveAndFlush(
                new UserIdentity(user, type, identifier, clock.instant()));
        return user;
    }

    @Transactional(readOnly = true)
    public User getById(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> ApiException.notFound("User not found"));
    }

    @Transactional
    public UserIdentity linkIdentity(UUID userId, IdentityType type, String identifier) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> ApiException.notFound("User not found"));

        Optional<UserIdentity> existing = userIdentityRepository.findByTypeAndIdentifier(type, identifier);
        if (existing.isPresent()) {
            if (existing.get().getUser().getId().equals(userId)) {
                return existing.get();
            }
            throw ApiException.conflict("This identity is already linked to another account");
        }

        return userIdentityRepository.saveAndFlush(
                new UserIdentity(user, type, identifier, clock.instant()));
    }

    @Transactional(readOnly = true)
    public List<UserIdentity> listIdentities(UUID userId) {
        return userIdentityRepository.findAllByUserId(userId);
    }

    @Transactional
    public User updateDisplayName(UUID userId, String displayName) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> ApiException.notFound("User not found"));
        if (displayName == null || displayName.isBlank()) {
            user.setDisplayName(null);
        } else {
            user.setDisplayName(displayName.trim());
        }
        return user;
    }

    @Transactional
    public int incrementTokenVersion(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> ApiException.notFound("User not found"));
        user.setTokenVersion(user.getTokenVersion() + 1);
        return user.getTokenVersion();
    }

    private String resolveDisplayName(String displayName, String identifier) {
        if (displayName != null && !displayName.isBlank()) {
            return displayName.trim();
        }
        int atIndex = identifier.indexOf('@');
        if (atIndex > 0) {
            return identifier.substring(0, atIndex);
        }
        return identifier;
    }
}
