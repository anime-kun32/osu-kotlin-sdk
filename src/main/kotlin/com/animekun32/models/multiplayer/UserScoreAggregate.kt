package com.animekun32.models.multiplayer

import kotlinx.serialization.Serializable
import com.animekun32.models.users.UserCompact

/** A user's combined result in a room (one row of a room leaderboard). */
@Serializable
data class UserScoreAggregate(
    /** Average accuracy over the playlist items the user completed. */
    val accuracy: Double,
    val attempts: Int,
    val completed: Int,
    val pp: Double,
    val roomId: Int,
    val totalScore: Long,
    val userId: Int,
    /** Rank in the room. Only included on [RoomLeaderboard.userScore]; leaderboard rows are already in rank order. */
    val position: Int? = null,
    val user: UserCompact? = null,
    val playlistItemAttempts: List<PlaylistItemAttempt>? = null
) {

    @Serializable
    data class PlaylistItemAttempt(
        val attempts: Int,
        /** Id of the [PlaylistItem]. */
        val id: Int,
        val passed: Boolean
    )
}
