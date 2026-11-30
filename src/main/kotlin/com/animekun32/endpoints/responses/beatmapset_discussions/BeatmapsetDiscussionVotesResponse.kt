package com.animekun32.endpoints.responses.beatmapset_discussions

import kotlinx.serialization.Serializable
import com.animekun32.models.beatmaps.BeatmapsetDiscussion
import com.animekun32.models.beatmaps.BeatmapsetDiscussionVote
import com.animekun32.models.users.UserCompact

@Serializable
data class BeatmapsetDiscussionVotesResponse(
    val discussions: List<BeatmapsetDiscussion>,
    val votes: List<BeatmapsetDiscussionVote>,
    val users: List<UserCompact>,
    val cursorString: String
)