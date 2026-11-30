package com.animekun32.endpoints.responses.beatmapset_discussions

import kotlinx.serialization.Serializable
import com.animekun32.models.beatmaps.Beatmapset
import com.animekun32.models.beatmaps.BeatmapsetDiscussion
import com.animekun32.models.beatmaps.BeatmapsetDiscussionPost
import com.animekun32.models.users.User

@Serializable
data class BeatmapsetDiscussionPostsResponse(
    val beatmapsets: List<Beatmapset>,
    val discussions: List<BeatmapsetDiscussion>,
    val posts: List<BeatmapsetDiscussionPost>,
    val users: List<User>,
    val cursorString: String
)