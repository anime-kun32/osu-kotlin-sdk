package com.animekun32.endpoints.requests.forum

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import com.animekun32.models.forums.ForumTopic
class EditTopicRequestImpl(
    val topicId: Int,
    val title: String
) : EndpointRequest<ForumTopic> {

    override fun endpoint(): String = "forums/topics/${topicId}"

    override suspend fun request(client: HttpClient): ForumTopic {
        val response = client.put(this.url) {
            contentType(ContentType.Application.Json)
            setBody(json.encodeToString(mapOf(
                "forum_topic[topic_title]" to title
            )))
        }
        return json.decodeFromString<ForumTopic>(response.bodyAsText())
    }
}