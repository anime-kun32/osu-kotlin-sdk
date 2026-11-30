package com.animekun32.models.teams

import kotlinx.serialization.Serializable

@Serializable
data class Team(
    /** URL to an image containing the team's flag/profile picture. */
    val flagUrl: String? = null,
    val id: Int,
    val name: String,
    /** The team's unique short identifier (max 4 characters). */
    val shortName: String
)
