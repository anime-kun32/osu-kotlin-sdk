package com.animekun32.models.medals

import kotlinx.serialization.Serializable

/**
 * A medal (achievement) that exists on osu!, in the shape the osu! website uses.
 * Load them with [MedalCatalog.fromJson]; the osu! API itself has no endpoint that lists medals.
 */
@Serializable
data class Medal(
    /** The id that appears as `achievementId` on a user's earned medals. */
    val id: Int,
    val name: String,
    val description: String? = null,
    /** The group the website sorts the medal into, for example "Skill" or "Hush-Hush". */
    val grouping: String,
    val ordering: Int = 0,
    val slug: String,
    /** The ruleset the medal belongs to, or `null` for medals of all rulesets. */
    val mode: String? = null,
    /** How to get the medal, for medals that have instructions. */
    val instructions: String? = null,
    val iconUrl: String? = null,
    /** How many players have the medal, when the list was exported. */
    val achievedCount: Int? = null,
    /** The share of players that have the medal (0 to 1), when the list was exported. */
    val achievedPercent: Double? = null
)
