package com.animekun32.events.impl

import com.animekun32.events.UserEventObject
import com.animekun32.enums.EventType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("usernameChange")
data class UsernameChangeEvent(
    override val id: Int? = null,
    override val createdAt: String? = null,

    val eventType: EventType = EventType.USERNAME_CHANGE,
    val user: UserEventObject
) : Event()