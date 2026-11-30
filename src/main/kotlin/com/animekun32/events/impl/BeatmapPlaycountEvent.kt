package com.animekun32.events.impl

import com.animekun32.events.BeatmapEventObject
import com.animekun32.enums.EventType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("beatmapPlaycount")
data class BeatmapPlaycountEvent(
    override val id: Int? = null,
    override val createdAt: String? = null,

    val eventType: EventType = EventType.BEATMAP_PLAYCOUNT,
    val beatmap: BeatmapEventObject,
    val count: Int
) : Event()