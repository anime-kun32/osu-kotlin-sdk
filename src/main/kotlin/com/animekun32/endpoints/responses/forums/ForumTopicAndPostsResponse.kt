package com.animekun32.endpoints.responses.forums

import kotlinx.serialization.Serializable
import com.animekun32.models.forums.ForumPost
import com.animekun32.models.forums.ForumTopic

@Serializable
data class ForumTopicAndPostsResponse (
    val posts: List<ForumPost>,
    val topic: ForumTopic,
    val cursorString: String? = null
)