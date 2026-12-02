package com.animekun32.models.multiplayer

import kotlinx.serialization.Serializable
import com.animekun32.models.beatmaps.Beatmap
import com.animekun32.models.scores.Mod

/** One beatmap (with its rules) in a room's playlist. */
@Serializable
data class PlaylistItem(
    val id: Int,
    val roomId: Int,
    val beatmapId: Int,
    val createdAt: String? = null,
    val rulesetId: Int,
    val allowedMods: List<Mod> = emptyList(),
    val requiredMods: List<Mod> = emptyList(),
    val freestyle: Boolean = false,
    val expired: Boolean = false,
    val ownerId: Int? = null,
    val playlistOrder: Int? = null,
    val playedAt: String? = null,
    val beatmap: Beatmap? = null
)
