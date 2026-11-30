package com.animekun32.endpoints.requests.chat

import com.animekun32.OsuKDK
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.chat.ChatUpdatesResponse
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*

class GetChatUpdatesRequestImpl(
    val historySince: Int?,
    val since: Long?,
    val includes: List<String>?
) : EndpointRequest<ChatUpdatesResponse> {

    override fun endpoint(): String = "chat/updates"

    override suspend fun request(client: HttpClient): ChatUpdatesResponse {
        val response = client.get(this.url) {
            parameter("history_since", historySince)
            parameter("since", since)
            includes?.forEach { parameter("includes[]", it) }
        }
        return OsuKDK.json.decodeFromString<ChatUpdatesResponse>(response.bodyAsText())
    }
}
