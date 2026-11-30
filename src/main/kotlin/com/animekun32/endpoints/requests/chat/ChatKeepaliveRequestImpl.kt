package com.animekun32.endpoints.requests.chat

import com.animekun32.OsuKDK
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.chat.ChatKeepaliveResponse
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*

class ChatKeepaliveRequestImpl(
    val historySince: Int?,
    val since: Long?
) : EndpointRequest<ChatKeepaliveResponse> {

    override fun endpoint(): String = "chat/ack"

    override suspend fun request(client: HttpClient): ChatKeepaliveResponse {
        val response = client.post(this.url) {
            parameter("history_since", historySince)
            parameter("since", since)
        }
        return OsuKDK.json.decodeFromString<ChatKeepaliveResponse>(response.bodyAsText())
    }
}
