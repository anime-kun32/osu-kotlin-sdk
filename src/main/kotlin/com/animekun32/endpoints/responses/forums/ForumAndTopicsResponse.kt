package com.animekun32.endpoints.responses.forums

import kotlinx.serialization.Serializable
import com.animekun32.models.forums.Forum
import com.animekun32.models.forums.ForumTopic

@Serializable
data class ForumAndTopicsResponse (
    val forum: Forum,
    val topics: List<ForumTopic>,
    val pinnedTopics: List<ForumTopic>
)