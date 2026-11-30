package com.animekun32.endpoints.responses.rankings

import kotlinx.serialization.Serializable
import com.animekun32.models.rankings.Spotlight

@Serializable
data class SpotlightsRankingResponse(
    val spotlights: List<Spotlight>
)