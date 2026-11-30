package com.animekun32.endpoints.requests.forum

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import com.animekun32.models.forums.ForumPost
class ReplyTopicRequestImpl(
    val topicId: Int,
    val bodyString: String
) : EndpointRequest<ForumPost> {
    override fun endpoint(): String = "forums/topics/${topicId}/reply"

    override suspend fun request(client: HttpClient): ForumPost {
        val response = client.post(this.url) {
            contentType(ContentType.Application.Json)
            setBody(json.encodeToString(mapOf(
                "body" to bodyString
            )))
        }
        return json.decodeFromString<ForumPost>(response.bodyAsText())
    }
}