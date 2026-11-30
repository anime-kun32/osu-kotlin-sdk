package com.animekun32.endpoints.responses.chat

import kotlinx.serialization.Serializable
import com.animekun32.models.chat.ChatChannel
import com.animekun32.models.users.UserCompact

@Serializable
data class GetChannelResponse(
    val channel: ChatChannel,
    val users: List<UserCompact>
)