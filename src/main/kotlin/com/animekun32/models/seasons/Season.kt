package com.animekun32.models.seasons

import kotlinx.serialization.Serializable

/** A playlist season (Spotlights). */
@Serializable
data class Season(
    val id: Int,
    val name: String,
    /** `null` while the season is ongoing. */
    val endDate: String? = null,
    val startDate: String? = null,
    /** Number of rooms in the season. */
    val roomCount: Int,
    val rulesetId: Int? = null,
    /** For osu!mania, `4` (4K) or `7` (7K). `null` if the season is not variant-specific. */
    val variantId: Int? = null
)
