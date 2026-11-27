package com.aichat.app.gemapp.modules.chat.mappers;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.aichat.app.gemapp.modules.chat.dto.ChatDtos;
import com.aichat.app.gemapp.modules.chat.entity.ChatRoom;
import com.aichat.app.gemapp.modules.chat.entity.ChatRoomMember;
import com.aichat.app.gemapp.modules.chat.entity.Message;
import com.aichat.app.gemapp.modules.user.entity.User;

import org.springframework.stereotype.Component;

@Component
public class ChatMapper {

    public ChatDtos.RoomSummary toRoomSummary(ChatRoom room, List<ChatRoomMember> members,
                                              Message lastMessage) {
        List<ChatDtos.MemberSummary> memberSummaries = members.stream()
                .map(this::toMemberSummary)
                .collect(Collectors.toList());

        return new ChatDtos.RoomSummary(
                room.getId(),
                room.getName(),
                room.getType(),
                room.getCreatedBy().getId(),
                room.getCreatedAt(),
                room.getUpdatedAt(),
                memberSummaries,
                lastMessage != null ? lastMessage.getContent() : null,
                lastMessage != null ? lastMessage.getCreatedAt() : null);
    }

    public ChatDtos.MemberSummary toMemberSummary(ChatRoomMember member) {
        User user = member.getUser();
        return new ChatDtos.MemberSummary(
                user.getId(),
                user.getDisplayName(),
                user.getRole().name());
    }

    public ChatDtos.MessageDto toMessageDto(Message message) {
        return new ChatDtos.MessageDto(
                message.getId(),
                message.getRoom().getId(),
                message.getSender() != null ? message.getSender().getId() : null,
                message.getSender() != null ? message.getSender().getDisplayName() : "AI",
                message.getContent(),
                message.getType(),
                message.getCreatedAt(),
                message.getReadAt() != null);
    }

    public List<ChatDtos.RoomSummary> toRoomSummaries(List<ChatRoom> rooms) {
        return rooms.stream().map(room -> toRoomSummary(room, null, null)).collect(Collectors.toList());
    }
}
