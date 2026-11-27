package com.android.chatapp.features.chat.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

import com.android.chatapp.core.network.ApiService
import com.android.chatapp.core.network.model.AiChatRequest
import com.android.chatapp.core.network.model.MessageDto
import com.android.chatapp.core.network.model.SendMessageRequest

import javax.inject.Inject

import dagger.hilt.android.lifecycle.HiltViewModel

data class MessageUi(
    val id: String,
    val text: String,
    val isOwn: Boolean,
    val timestamp: String,
    val type: String // "USER" or "AI"
)

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val apiService: ApiService
) : ViewModel() {

    private val _messages = MutableStateFlow(emptyList<MessageUi>())
    val messages = _messages

    private val roomId = "demo-room-1"
    private val me = "me"

    fun loadMessages() {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val response = apiService.getMessages(roomId, page = 0, size = 50)
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        response.body()?.messages?.let { msgs ->
                            _messages.value = msgs.map { toUi(it) }
                        }
                    }
                }
            }
        }
    }

    fun sendMessage(text: String) {
        if (text.isBlank()) return

        val now = java.time.Instant.now().toString()
        val userMsg = MessageUi(
            id = "tmp-${System.currentTimeMillis()}",
            text = text,
            isOwn = true,
            timestamp = now,
            type = "USER"
        )
        val current = _messages.value
        _messages.value = current + userMsg

        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val response = apiService.sendMessage(roomId, SendMessageRequest(text))
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        response.body()?.let { saved ->
                            val updated = _messages.value.map {
                                if (it.id == userMsg.id) toUi(saved) else it
                            }
                            _messages.value = updated
                        }
                        fetchAiReply(text)
                    }
                }
            }
        }
    }

    private fun fetchAiReply(userText: String) {
        viewModelScope.launch {
            val reply = withContext(Dispatchers.IO) {
                val aiResponse = apiService.aiChat(AiChatRequest(userText))
                if (aiResponse.isSuccessful) {
                    aiResponse.body()?.reply ?: "I'm here. What's next?"
                } else {
                    "The AI is quiet right now. Try again in a moment."
                }
            }
            withContext(Dispatchers.Main) {
                val now = java.time.Instant.now().toString()
                _messages.value = _messages.value + MessageUi(
                    id = "ai-${System.currentTimeMillis()}",
                    text = reply,
                    isOwn = false,
                    timestamp = now,
                    type = "AI"
                )
            }
        }
    }

    private fun toUi(dto: MessageDto): MessageUi {
        return MessageUi(
            id = dto.id,
            text = dto.content,
            isOwn = dto.senderId == me || dto.senderDisplayName == "Demo User",
            timestamp = dto.createdAt ?: "",
            type = dto.type
        )
    }
}
