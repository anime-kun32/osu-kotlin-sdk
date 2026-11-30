package com.animekun32.models.beatmaps

import kotlinx.serialization.Serializable

@Serializable
open class BeatmapDifficultyAttributes(
    val starRating: Float? = null,
    val maxCombo: Int? = null,
    val aimDifficulty: Float? = null,
    val aimDifficultSliderCount: Float? = null,
    val speedDifficulty: Float? = null,
    val speedNoteCount: Float? = null,
    val sliderFactor: Float? = null,
    val aimDifficultStrainCount: Float? = null,
    val speedDifficultStrainCount: Float? = null,
    val monoStaminaFactor: Float? = null,

    // osu! (added to the API docs after 2025-09)
    val flashlightDifficulty: Float? = null,
    val readingDifficulty: Float? = null,
    val aimTopWeightedSliderFactor: Float? = null,
    val speedTopWeightedSliderFactor: Float? = null,
    val readingDifficultNoteCount: Float? = null,
    val nestedScorePerObject: Float? = null,
    val legacyScoreBaseMultiplier: Float? = null,
    val maximumLegacyComboScore: Float? = null,

    // osu!taiko
    val rhythmDifficultyFactor: Float? = null,
    val consistencyFactor: Float? = null,
)