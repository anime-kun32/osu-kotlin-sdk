package com.animekun32.endpoints.requests.forum

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.forums.ForumTopicResponse
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
class GetTopicListingRequestImpl(
    val forumId: String?,
    val sort: String?,
    val limit: Int?,
    val cursorString: String?
) : EndpointRequest<ForumTopicResponse> {

    override fun endpoint(): String = "forums/topics"

    override suspend fun request(client: HttpClient): ForumTopicResponse {
        val response = client.get(this.url) {
            parameter("forum_id", forumId)
            parameter("sort", sort)
            parameter("limit", limit)
            parameter("cursor_string", cursorString)
        }
        return json.decodeFromString<ForumTopicResponse>(response.bodyAsText())
    }
}