package com.animekun32.models.scores

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.booleanOrNull
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.floatOrNull

/**
 * A single configured gameplay mod.
 *
 * The names and value types of [settings] depend on the mod, so they are kept as a raw
 * JSON object instead of a fixed class (a fixed class silently drops every setting it
 * doesn't know about). The most common settings have typed accessors below; use
 * [setting] for anything else.
 *
 * See https://github.com/ppy/osu-web/blob/master/database/mods.json for all known mods/settings.
 */
@Serializable
data class Mod(
    val acronym: String,
    val settings: JsonObject? = null
) {

    val speedChange: Float? get() = float("speed_change")
    val adjustPitch: Boolean? get() = bool("adjust_pitch")
    val restart: Boolean? get() = bool("restart")
    val accuracyJudgeMode: String? get() = string("accuracy_judge_mode")
    val circleSize: Float? get() = float("circle_size")
    val approachRate: Float? get() = float("approach_rate")
    val drainRate: Float? get() = float("drain_rate")
    val overallDifficulty: Float? get() = float("overall_difficulty")

    /** Raw value of a setting, or null if the mod doesn't have it configured. */
    fun setting(key: String): JsonElement? = settings?.get(key)

    private fun primitive(key: String): JsonPrimitive? = settings?.get(key) as? JsonPrimitive
    private fun float(key: String): Float? = primitive(key)?.floatOrNull
    private fun bool(key: String): Boolean? = primitive(key)?.booleanOrNull
    private fun string(key: String): String? = primitive(key)?.takeIf { it.isString }?.contentOrNull
}
