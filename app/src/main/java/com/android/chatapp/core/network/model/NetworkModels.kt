package com.android.chatapp.core.network.model

data class ChatRoomListResponse(
    val rooms: List<RoomSummary> = emptyList()
)

data class RoomSummary(
    val id: String,
    val name: String?,
    val type: String?,
    val createdById: String?,
    val createdAt: String?,
    val updatedAt: String?,
    val members: List<MemberSummary> = emptyList(),
    val lastMessage: String? = null,
    val lastMessageAt: String? = null
)

data class MemberSummary(
    val id: String,
    val displayName: String?,
    val role: String?
)

data class MessageListResponse(
    val messages: List<MessageDto> = emptyList()
)

data class MessageDto(
    val id: String,
    val roomId: String,
    val senderId: String?,
    val senderDisplayName: String?,
    val content: String,
    val type: String,
    val createdAt: String?,
    val read: Boolean? = null
)

data class CreateRoomRequest(
    val name: String,
    val type: String,
    val memberIds: List<String> = emptyList()
)

data class SendMessageRequest(
    val content: String
)

data class AiChatRequest(
    val message: String
)

data class AiChatResponse(
    val reply: String
)
