package com.animekun32.endpoints.responses.beatmapsets

import kotlinx.serialization.Serializable
import com.animekun32.models.beatmaps.BeatmapsetEvents
import com.animekun32.models.users.UserCompact

@Serializable
data class BeatmapsetEventsResponse(
    val events: List<BeatmapsetEvents>,
    val reviewsConfig: ReviewsConfig? = null,
    val users: List<UserCompact>
) {
    @Serializable
    data class ReviewsConfig(val maxBlocks: Int)
}