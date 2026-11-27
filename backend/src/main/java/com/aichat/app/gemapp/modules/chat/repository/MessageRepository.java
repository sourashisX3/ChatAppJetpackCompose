package com.aichat.app.gemapp.modules.chat.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.aichat.app.gemapp.modules.chat.entity.Message;

@Repository
public interface MessageRepository extends JpaRepository<Message, UUID> {

    @Query("select m from Message m where m.room.id = :roomId order by m.createdAt asc")
    List<Message> findByRoomIdOrderByCreatedAtAsc(@Param("roomId") UUID roomId, Pageable pageable);

    List<Message> findByRoomIdOrderByCreatedAtAsc(UUID roomId);
}
