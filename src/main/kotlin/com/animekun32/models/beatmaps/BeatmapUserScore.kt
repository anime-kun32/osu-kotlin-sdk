package com.animekun32.models.beatmaps

import kotlinx.serialization.Serializable
import com.animekun32.models.scores.Score

@Serializable
data class BeatmapUserScore(
    val position: Int,
    val score: Score
)