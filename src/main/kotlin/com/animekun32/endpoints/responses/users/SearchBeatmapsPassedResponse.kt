package com.animekun32.endpoints.responses.users

import kotlinx.serialization.Serializable
import com.animekun32.models.beatmaps.Beatmap

@Serializable
data class SearchBeatmapsPassedResponse(
    val beatmapsPassed: List<Beatmap>
)