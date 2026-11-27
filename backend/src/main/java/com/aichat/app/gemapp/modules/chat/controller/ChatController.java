package com.aichat.app.gemapp.modules.chat.controller;

import java.security.Principal;
import java.util.UUID;

import com.aichat.app.gemapp.core.security.AuthPrincipal;
import com.aichat.app.gemapp.modules.chat.dto.ChatDtos;
import com.aichat.app.gemapp.modules.chat.service.ChatService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/chat")
public class ChatController {

    private static final UUID DEMO_USER_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    private UUID currentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof AuthPrincipal principal) {
            return principal.userId();
        }
        return DEMO_USER_ID;
    }

    @GetMapping("/rooms")
    public ChatDtos.RoomListResponse listRooms() {
        return chatService.listRooms(currentUserId());
    }

    @PostMapping("/rooms/direct/{userId}")
    public ChatDtos.RoomSummary createDirectRoom(@PathVariable UUID userId) {
        return chatService.createOrGetDirectRoom(currentUserId(), userId);
    }

    @PostMapping("/rooms/group")
    public ChatDtos.RoomSummary createGroupRoom(@Valid @RequestBody ChatDtos.CreateRoomRequest request) {
        return chatService.createGroupRoom(currentUserId(), request);
    }

    @PostMapping("/rooms/{roomId}/messages")
    public ChatDtos.MessageDto sendMessage(@PathVariable UUID roomId,
                                           @Valid @RequestBody ChatDtos.SendMessageRequest request) {
        return chatService.sendMessage(currentUserId(), roomId, request);
    }

    @GetMapping("/rooms/{roomId}/messages")
    public ChatDtos.MessageListResponse getMessages(@PathVariable UUID roomId,
                                                    @RequestParam(defaultValue = "0") int page,
                                                    @RequestParam(defaultValue = "20") int size) {
        return chatService.getMessages(currentUserId(), roomId, page, size);
    }
}
