package com.animekun32.models.teams

import kotlinx.serialization.Serializable
import com.animekun32.models.users.User

/** A [Team] with additional attributes. */
@Serializable
data class TeamExtended(
    // Team
    val flagUrl: String? = null,
    val id: Int,
    val name: String,
    val shortName: String,

    // TeamExtended
    val coverUrl: String? = null,
    val createdAt: String,
    val defaultRulesetId: Int,
    val description: String? = null,
    /** Whether the team is currently accepting member applications. */
    val isOpen: Boolean,
    /** The URL displayed on the team's profile page. */
    val url: String? = null,

    // Optional attributes of Team
    val emptySlots: Int? = null,
    val leader: User? = null,
    /** Members of the team, excluding the leader. */
    val members: List<User>? = null,
    val statistics: TeamStatistics? = null
)
