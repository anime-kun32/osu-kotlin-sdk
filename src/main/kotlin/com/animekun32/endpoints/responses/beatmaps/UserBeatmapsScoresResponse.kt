package com.animekun32.endpoints.responses.beatmaps

import kotlinx.serialization.Serializable
import com.animekun32.models.scores.Score

@Serializable
data class UserBeatmapsScoresResponse(
    val scores: List<Score>
)