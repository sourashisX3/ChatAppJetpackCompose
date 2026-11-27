package com.aichat.app.gemapp.modules.chat.service;

import java.time.Clock;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.aichat.app.gemapp.core.error.ApiException;
import com.aichat.app.gemapp.modules.chat.dto.ChatDtos;
import com.aichat.app.gemapp.modules.chat.entity.ChatRoom;
import com.aichat.app.gemapp.modules.chat.entity.ChatRoomMember;
import com.aichat.app.gemapp.modules.chat.entity.Message;
import com.aichat.app.gemapp.modules.chat.entity.MessageType;
import com.aichat.app.gemapp.modules.chat.entity.RoomType;
import com.aichat.app.gemapp.modules.chat.repository.ChatRoomMemberRepository;
import com.aichat.app.gemapp.modules.chat.repository.ChatRoomRepository;
import com.aichat.app.gemapp.modules.chat.repository.MessageRepository;
import com.aichat.app.gemapp.modules.chat.mappers.ChatMapper;
import com.aichat.app.gemapp.modules.user.entity.User;
import com.aichat.app.gemapp.modules.user.repository.UserRepository;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ChatService {

    private final ChatRoomRepository chatRoomRepository;
    private final ChatRoomMemberRepository chatRoomMemberRepository;
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final ChatMapper chatMapper;
    private final Clock clock;

    public ChatService(ChatRoomRepository chatRoomRepository,
                       ChatRoomMemberRepository chatRoomMemberRepository,
                       MessageRepository messageRepository,
                       UserRepository userRepository,
                       ChatMapper chatMapper,
                       Clock clock) {
        this.chatRoomRepository = chatRoomRepository;
        this.chatRoomMemberRepository = chatRoomMemberRepository;
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
        this.chatMapper = chatMapper;
        this.clock = clock;
    }

    @Transactional(readOnly = true)
    public ChatDtos.RoomListResponse listRooms(UUID userId) {
        List<ChatRoom> rooms = chatRoomRepository.findByMemberUserId(userId);
        return new ChatDtos.RoomListResponse(
                rooms.stream()
                        .map(room -> {
                            List<ChatRoomMember> members = chatRoomMemberRepository.findByRoomId(room.getId());
                            List<Message> messages = messageRepository.findByRoomIdOrderByCreatedAtAsc(
                                    room.getId(), PageRequest.of(0, 1, Sort.by("createdAt").descending()));
                            Message lastMessage = messages.isEmpty() ? null : messages.get(0);
                            return chatMapper.toRoomSummary(room, members, lastMessage);
                        })
                        .toList());
    }

    @Transactional
    public ChatDtos.RoomSummary createOrGetDirectRoom(UUID userId, UUID otherUserId) {
        User otherUser = userRepository.findById(otherUserId)
                .orElseThrow(() -> ApiException.notFound("User not found"));

        Optional<ChatRoom> existing = chatRoomRepository.findByMemberUserId(userId).stream()
                .filter(room -> room.getType() == RoomType.DIRECT)
                .filter(room -> chatRoomMemberRepository.findByRoomId(room.getId()).stream()
                        .anyMatch(m -> m.getUser().getId().equals(otherUserId)))
                .findFirst();

        if (existing.isPresent()) {
            return toSummary(existing.get(), userId);
        }

        User currentUser = userRepository.findById(userId)
                .orElseThrow(() -> ApiException.notFound("User not found"));

        ChatRoom room = chatRoomRepository.saveAndFlush(new ChatRoom(null, RoomType.DIRECT, currentUser));
        chatRoomMemberRepository.saveAndFlush(new ChatRoomMember(room, currentUser));
        chatRoomMemberRepository.saveAndFlush(new ChatRoomMember(room, otherUser));

        return toSummary(room, userId);
    }

    @Transactional
    public ChatDtos.RoomSummary createGroupRoom(UUID userId, ChatDtos.CreateRoomRequest request) {
        User createdBy = userRepository.findById(userId)
                .orElseThrow(() -> ApiException.notFound("User not found"));

        if (request.name() == null || request.name().isBlank()) {
            throw ApiException.badRequest("Group name is required");
        }

        if (chatRoomRepository.existsByNameAndType(request.name(), RoomType.GROUP)) {
            throw ApiException.conflict("A group with this name already exists");
        }

        ChatRoom room = chatRoomRepository.saveAndFlush(
                new ChatRoom(request.name().trim(), RoomType.GROUP, createdBy));
        chatRoomMemberRepository.saveAndFlush(new ChatRoomMember(room, createdBy));

        if (request.memberIds() != null) {
            for (UUID memberId : request.memberIds()) {
                if (memberId.equals(userId)) {
                    continue;
                }
                User member = userRepository.findById(memberId)
                        .orElseThrow(() -> ApiException.notFound("Member not found: " + memberId));
                if (!chatRoomMemberRepository.existsByRoomIdAndUserId(room.getId(), memberId)) {
                    chatRoomMemberRepository.saveAndFlush(new ChatRoomMember(room, member));
                }
            }
        }

        return toSummary(room, userId);
    }

    @Transactional
    public ChatDtos.MessageDto sendMessage(UUID userId, UUID roomId, ChatDtos.SendMessageRequest request) {
        User sender = userRepository.findById(userId)
                .orElseThrow(() -> ApiException.notFound("User not found"));

        ChatRoom room = chatRoomRepository.findById(roomId)
                .orElseThrow(() -> ApiException.notFound("Room not found"));

        boolean isMember = chatRoomMemberRepository.findByRoomId(roomId).stream()
                .anyMatch(m -> m.getUser().getId().equals(userId));
        if (!isMember) {
            throw ApiException.forbidden("You are not a member of this room");
        }

        Message message = messageRepository.saveAndFlush(
                new Message(room, sender, request.content().trim(), MessageType.USER));

        return chatMapper.toMessageDto(message);
    }

    @Transactional(readOnly = true)
    public ChatDtos.MessageListResponse getMessages(UUID userId, UUID roomId, int page, int size) {
        ChatRoom room = chatRoomRepository.findById(roomId)
                .orElseThrow(() -> ApiException.notFound("Room not found"));

        boolean isMember = chatRoomMemberRepository.findByRoomId(roomId).stream()
                .anyMatch(m -> m.getUser().getId().equals(userId));
        if (!isMember) {
            throw ApiException.forbidden("You are not a member of this room");
        }

        PageRequest pageable = PageRequest.of(page, size, Sort.by("createdAt").ascending());
        List<Message> messages = messageRepository.findByRoomIdOrderByCreatedAtAsc(roomId, pageable);

        return new ChatDtos.MessageListResponse(
                messages.stream()
                        .map(chatMapper::toMessageDto)
                        .toList());
    }

    private ChatDtos.RoomSummary toSummary(ChatRoom room, UUID currentUserId) {
        List<ChatRoomMember> members = chatRoomMemberRepository.findByRoomId(room.getId());
        List<Message> messages = messageRepository.findByRoomIdOrderByCreatedAtAsc(
                room.getId(), PageRequest.of(0, 1, Sort.by("createdAt").descending()));
        Message lastMessage = messages.isEmpty() ? null : messages.get(0);
        return chatMapper.toRoomSummary(room, members, lastMessage);
    }
}
