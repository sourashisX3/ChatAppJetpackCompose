package com.aichat.app.gemapp.modules.chat.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.aichat.app.gemapp.modules.chat.entity.ChatRoom;
import com.aichat.app.gemapp.modules.chat.entity.RoomType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatRoomRepository extends JpaRepository<ChatRoom, UUID> {

    @Query("select cr from ChatRoom cr left join cr.members m where m.user.id = :userId order by cr.updatedAt desc")
    List<ChatRoom> findByMemberUserId(@Param("userId") UUID userId);

    Optional<ChatRoom> findByNameAndType(String name, RoomType type);

    @Query("select cr from ChatRoom cr where cr.createdBy.id = :userId")
    List<ChatRoom> findByCreatedById(@Param("userId") UUID userId);

    boolean existsByNameAndType(String name, RoomType type);
}
