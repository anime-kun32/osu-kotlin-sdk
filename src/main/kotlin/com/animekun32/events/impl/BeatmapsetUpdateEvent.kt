package com.animekun32.events.impl

import com.animekun32.events.UserEventObject
import com.animekun32.events.BeatmapsetEventObject
import com.animekun32.enums.EventType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("beatmapsetUpdate")
data class BeatmapsetUpdateEvent(
    override val id: Int? = null,
    override val createdAt: String? = null,

    val eventType: EventType = EventType.BEATMAPSET_UPDATE,
    val beatmapset: BeatmapsetEventObject,
    val user: UserEventObject
) : Event()