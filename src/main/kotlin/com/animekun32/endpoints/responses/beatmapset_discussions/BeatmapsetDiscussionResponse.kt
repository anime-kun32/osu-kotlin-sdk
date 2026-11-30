package com.animekun32.endpoints.responses.beatmapset_discussions

import kotlinx.serialization.Serializable
import com.animekun32.models.beatmaps.Beatmap
import com.animekun32.models.beatmaps.Beatmapset
import com.animekun32.models.beatmaps.BeatmapsetDiscussion
import com.animekun32.models.users.User

@Serializable
data class BeatmapsetDiscussionResponse(
    val beatmaps: List<Beatmap>,
    val beatmapsets: List<Beatmapset>,
    val discussions: List<BeatmapsetDiscussion>,
    val includedDiscussions: List<BeatmapsetDiscussion>,
    val users: List<User>,
    val reviewsConfig: ReviewsConfig,
    val cursorString: String
) {
    @Serializable
    data class ReviewsConfig(
        val maxBlocks: Int,
    )
}