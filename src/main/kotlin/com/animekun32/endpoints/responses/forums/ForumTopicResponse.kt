package com.animekun32.endpoints.responses.forums

import kotlinx.serialization.Serializable
import com.animekun32.models.forums.ForumTopic

@Serializable
data class ForumTopicResponse(
    val topics: List<ForumTopic>,
    val cursorString: String
)