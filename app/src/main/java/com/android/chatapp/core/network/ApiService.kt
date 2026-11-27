package com.android.chatapp.core.network

import com.android.chatapp.core.network.model.AiChatRequest
import com.android.chatapp.core.network.model.AiChatResponse
import com.android.chatapp.core.network.model.ChatRoomListResponse
import com.android.chatapp.core.network.model.MessageDto
import com.android.chatapp.core.network.model.MessageListResponse
import com.android.chatapp.core.network.model.RoomSummary
import com.android.chatapp.core.network.model.SendMessageRequest

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("api/v1/chat/rooms")
    suspend fun getRooms(): Response<ChatRoomListResponse>

    @POST("api/v1/chat/rooms/direct/{userId}")
    suspend fun createDirectRoom(@Path("userId") userId: String): Response<RoomSummary>

    @POST("api/v1/chat/rooms/{roomId}/messages")
    suspend fun sendMessage(@Path("roomId") roomId: String, @Body body: SendMessageRequest): Response<MessageDto>

    @GET("api/v1/chat/rooms/{roomId}/messages")
    suspend fun getMessages(
        @Path("roomId") roomId: String,
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 20
    ): Response<MessageListResponse>

    @POST("api/v1/ai/chat")
    suspend fun aiChat(@Body body: AiChatRequest): Response<AiChatResponse>
}
