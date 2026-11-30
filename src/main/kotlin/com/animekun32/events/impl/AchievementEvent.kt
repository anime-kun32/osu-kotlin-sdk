package com.animekun32.events.impl

import com.animekun32.events.UserEventObject
import com.animekun32.events.AchievementEventObject
import com.animekun32.enums.EventType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("achievement")
data class AchievementEvent(
    override val id: Int? = null,
    override val createdAt: String? = null,

    val eventType: EventType = EventType.ACHIEVEMENT,
    val achievement: AchievementEventObject,
    val user: UserEventObject
) : Event()