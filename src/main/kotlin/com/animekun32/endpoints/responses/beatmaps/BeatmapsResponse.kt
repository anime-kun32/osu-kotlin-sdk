package com.animekun32.endpoints.responses.beatmaps

import kotlinx.serialization.Serializable
import com.animekun32.models.beatmaps.Beatmap

@Serializable
data class BeatmapsResponse(
    val beatmaps: List<Beatmap>
)