package com.animekun32.endpoints.responses.beatmap_pack

import kotlinx.serialization.Serializable
import com.animekun32.models.beatmaps.BeatmapPack

@Serializable
data class BeatmapPackResponse(
    val beatmapPacks: List<BeatmapPack>,
    val cursorString: String
)