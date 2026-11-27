package com.aichat.app.gemapp.modules.user.service;

import java.util.UUID;

import com.aichat.app.gemapp.modules.user.entity.User;
import com.aichat.app.gemapp.modules.user.entity.UserRole;
import com.aichat.app.gemapp.modules.user.entity.UserStatus;
import com.aichat.app.gemapp.modules.user.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    private static final String DEMO_USER_ID = "00000000-0000-0000-0000-000000000001";

    @Bean
    CommandLineRunner seedDemoUser(UserRepository userRepository) {
        return args -> {
            if (!userRepository.existsById(UUID.fromString(DEMO_USER_ID))) {
                User demo = new User("Demo User");
                demo.setId(UUID.fromString(DEMO_USER_ID));
                demo.setRole(UserRole.USER);
                demo.setStatus(UserStatus.ACTIVE);
                userRepository.save(demo);
            }
        };
    }
}
