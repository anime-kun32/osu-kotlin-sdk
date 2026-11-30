package com.animekun32.models.chat

import com.animekun32.enums.ChannelType
import kotlinx.serialization.Serializable

@Serializable
data class ChatChannel(
    val channelId: Int,
    val name: String,
    val description: String? = null,
    val icon: String? = null,
    val type: ChannelType,
    val messageLengthLimit: Int? = null,
    val moderated: Boolean? = null,
    val uuid: String? = null,

    /** Only present on some responses. */
    val activeUserCount: Int? = null,
    val currentUserAttributes: CurrentUserAttributes? = null,
    val lastMessageId: Long? = null,
    /** Deprecated by osu-web; use [CurrentUserAttributes.lastReadId]. */
    val lastReadId: Long? = null,
    /** User ids in the channel (not included for public channels). */
    val users: List<Int>? = null
) {

    @Serializable
    data class CurrentUserAttributes(
        val canMessage: Boolean? = null,
        val canMessageError: String? = null,
        val lastReadId: Long? = null
    )
}