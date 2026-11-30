package com.animekun32.models.teams

import kotlinx.serialization.Serializable

/** Gameplay statistics of a team, for a certain ruleset. */
@Serializable
data class TeamStatistics(
    val playCount: Long,
    val rankedScore: Long,
    val performance: Long,
    /** Current rank of this team in the respective ruleset's rankings. */
    val rank: Int? = null,
    val rulesetId: Int? = null,
    val teamId: Int? = null
)
