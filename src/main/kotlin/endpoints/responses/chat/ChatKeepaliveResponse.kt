package endpoints.responses.chat

import kotlinx.serialization.Serializable
import models.chat.UserSilence

@Serializable
data class ChatKeepaliveResponse(
    val silences: List<UserSilence>
)
