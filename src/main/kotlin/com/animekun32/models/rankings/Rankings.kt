package com.animekun32.models.rankings

import kotlinx.serialization.Serializable
import com.animekun32.models.beatmaps.Beatmapset
import com.animekun32.models.users.UserStatistics

@Serializable
data class Rankings(
    val beatmapsets: List<Beatmapset>? = null,
    val ranking: List<UserStatistics>,
    val spotlight: Spotlight? = null,
    val total: Int,
    val cursor: Cursor
) {

    @Serializable
    data class Cursor(
        val page: String? = null
    )
}