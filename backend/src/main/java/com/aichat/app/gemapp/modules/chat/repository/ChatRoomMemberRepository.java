package com.aichat.app.gemapp.modules.chat.repository;

import java.util.List;
import java.util.UUID;

import com.aichat.app.gemapp.modules.chat.entity.ChatRoomMember;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatRoomMemberRepository extends JpaRepository<ChatRoomMember, UUID> {

    List<ChatRoomMember> findByUserId(UUID userId);

    @Query("select m from ChatRoomMember m where m.room.id = :roomId")
    List<ChatRoomMember> findByRoomId(@Param("roomId") UUID roomId);

    boolean existsByRoomIdAndUserId(UUID roomId, UUID userId);
}
