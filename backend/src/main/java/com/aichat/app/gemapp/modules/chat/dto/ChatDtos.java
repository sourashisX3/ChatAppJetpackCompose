package com.aichat.app.gemapp.modules.chat.dto;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.aichat.app.gemapp.modules.chat.entity.MessageType;
import com.aichat.app.gemapp.modules.chat.entity.RoomType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public final class ChatDtos {

    private ChatDtos() {
    }

    public record CreateRoomRequest(
            @NotBlank @Size(max = 120) String name,
            RoomType type,
            List<UUID> memberIds) {
    }

    public record SendMessageRequest(
            @NotBlank @Size(max = 4000) String content) {
    }

    public record MemberSummary(
            UUID id,
            String displayName,
            String role) {
    }

    public record RoomSummary(
            UUID id,
            String name,
            RoomType type,
            UUID createdById,
            Instant createdAt,
            Instant updatedAt,
            List<MemberSummary> members,
            String lastMessage,
            Instant lastMessageAt) {
    }

    public record MessageDto(
            UUID id,
            UUID roomId,
            UUID senderId,
            String senderDisplayName,
            String content,
            MessageType type,
            Instant createdAt,
            Boolean read) {
    }

    public record RoomListResponse(List<RoomSummary> rooms) {
    }

    public record MessageListResponse(List<MessageDto> messages) {
    }
}
