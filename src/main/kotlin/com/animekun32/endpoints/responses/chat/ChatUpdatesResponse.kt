package com.animekun32.endpoints.responses.chat

import kotlinx.serialization.Serializable
import com.animekun32.models.chat.ChatChannel
import com.animekun32.models.chat.UserSilence

@Serializable
data class ChatUpdatesResponse(
    val presence: List<ChatChannel>? = null,
    val silences: List<UserSilence>? = null
)
