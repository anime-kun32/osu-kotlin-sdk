package com.animekun32.models.beatmaps

import kotlinx.serialization.Serializable
import com.animekun32.models.scores.Score

@Serializable
data class BeatmapScores(
    val scores: List<Score>,
    val userScores: BeatmapUserScore? = null
)