package endpoints.responses.chat

import kotlinx.serialization.Serializable
import models.chat.ChatChannel
import models.chat.UserSilence

@Serializable
data class ChatUpdatesResponse(
    val presence: List<ChatChannel>? = null,
    val silences: List<UserSilence>? = null
)
