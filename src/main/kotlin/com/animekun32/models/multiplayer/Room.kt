package com.animekun32.models.multiplayer

import kotlinx.serialization.Serializable
import com.animekun32.models.users.UserCompact

/**
 * A multiplayer (playlist) room. Daily Challenges are rooms too, with [category] `daily_challenge`.
 *
 * osu! includes some properties only on some endpoints, so those are nullable:
 * the room list has [currentPlaylistItem], [difficultyRange], [host], [playlistItemStats] and
 * [recentParticipants]; `getRoom` has [host], [playlist], [recentParticipants] and [currentUserScore].
 */
@Serializable
data class Room(
    val id: Int,
    val name: String,
    val description: String? = null,
    val category: String,
    val status: String,
    val type: String,
    val userId: Int,
    /** ISO 8601 time. `null` for rooms that have no schedule. */
    val startsAt: String? = null,
    /** ISO 8601 time. `null` for rooms that never end. */
    val endsAt: String? = null,
    val maxAttempts: Int? = null,
    val maxParticipants: Int? = null,
    val participantCount: Int? = null,
    val channelId: Int? = null,
    val active: Boolean,
    val hasPassword: Boolean,
    val queueMode: String,
    val autoSkip: Boolean,
    val pinned: Boolean? = null,

    val currentPlaylistItem: PlaylistItem? = null,
    val difficultyRange: DifficultyRange? = null,
    val host: UserCompact? = null,
    val playlist: List<PlaylistItem>? = null,
    val playlistItemStats: PlaylistItemStats? = null,
    val recentParticipants: List<UserCompact>? = null,
    /** Only when the request is made as a user. */
    val currentUserScore: UserScoreAggregate? = null
) {

    @Serializable
    data class DifficultyRange(
        val max: Float,
        val min: Float
    )

    @Serializable
    data class PlaylistItemStats(
        val countActive: Int,
        val countTotal: Int,
        val rulesetIds: List<Int>
    )
}
