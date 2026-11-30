package com.animekun32.endpoints.responses.chat

import kotlinx.serialization.Serializable
import com.animekun32.models.chat.ChatChannel
import com.animekun32.models.chat.ChatMessage

@Serializable
data class CreateNewPMResponse(
    val channel: ChatChannel,
    val message: ChatMessage,
    val newChannelId: Int
)