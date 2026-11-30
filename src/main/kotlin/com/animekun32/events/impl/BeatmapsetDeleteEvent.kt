package com.animekun32.events.impl

import com.animekun32.events.BeatmapsetEventObject
import com.animekun32.enums.EventType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("beatmapsetDelete")
data class BeatmapsetDeleteEvent(
    override val id: Int? = null,
    override val createdAt: String? = null,

    val eventType: EventType = EventType.BEATMAPSET_DELETE,
    val beatmapset: BeatmapsetEventObject
) : Event()