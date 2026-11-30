package com.animekun32.endpoints.responses.beatmaps

import kotlinx.serialization.Serializable
import com.animekun32.models.beatmaps.BeatmapDifficultyAttributes

@Serializable
data class BeatmapDifficultyAttributesResponse(
    val attributes: BeatmapDifficultyAttributes
)