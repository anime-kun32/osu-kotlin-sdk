package com.animekun32.endpoints.responses.chat

import kotlinx.serialization.Serializable
import com.animekun32.models.chat.UserSilence

@Serializable
data class ChatKeepaliveResponse(
    val silences: List<UserSilence>
)
