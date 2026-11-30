package com.animekun32.models.seasons

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** A ranking division within a [Season]. */
@Serializable
data class SeasonDivision(
    val id: Int,
    val name: String,
    /** Colour tier token used for display. */
    val colourTier: String,
    @SerialName("image@2x_url") val image2xUrl: String? = null,
    val imageUrl: String,
    /** Inclusive upper percentile of the season's participants for this division, in `[0, 1]`. */
    val threshold: Float
)
