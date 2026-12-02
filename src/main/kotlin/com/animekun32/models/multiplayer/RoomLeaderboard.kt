package com.animekun32.models.multiplayer

import kotlinx.serialization.Serializable

@Serializable
data class RoomLeaderboard(
    /** Rows in rank order, best first. */
    val leaderboard: List<UserScoreAggregate>,
    /** The authenticated user's own row. `null` without a user (for example with client credentials). */
    val userScore: UserScoreAggregate? = null
)
