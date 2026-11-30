package com.animekun32.endpoints.responses.scores

import kotlinx.serialization.Serializable
import com.animekun32.models.scores.Score

@Serializable
data class ScoreResponse(
    val scores: List<Score>,
    val cursorString: String? = null
)