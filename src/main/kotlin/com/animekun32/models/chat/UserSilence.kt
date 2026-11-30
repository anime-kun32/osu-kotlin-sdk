package com.animekun32.models.chat

import kotlinx.serialization.Serializable

/** A record indicating a user was silenced. */
@Serializable
data class UserSilence(
    val id: Int,
    /** Id of the user that was silenced. */
    val userId: Int
)
