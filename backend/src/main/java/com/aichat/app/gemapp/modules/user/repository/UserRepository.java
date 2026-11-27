package com.aichat.app.gemapp.modules.user.repository;

import java.util.UUID;

import com.aichat.app.gemapp.modules.user.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, UUID> {
}
