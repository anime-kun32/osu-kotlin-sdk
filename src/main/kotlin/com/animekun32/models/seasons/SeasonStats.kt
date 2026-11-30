package com.animekun32.models.seasons

import kotlinx.serialization.Serializable

/** A user's ranking in a [Season]. */
@Serializable
data class SeasonStats(
    val division: SeasonDivision,
    val rank: Int,
    val season: Season,
    /** Weighted season score. */
    val totalScore: Double
)
