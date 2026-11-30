package com.animekun32.endpoints.requests.chat

import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.statement.bodyAsText
import com.animekun32.models.chat.ChatMessage
import com.animekun32.OsuKDK

class GetChannelMessagesRequestImpl(
    val channelId: Int,
    val limit: Int?,
    val since: Int?,
    val until: Int?
) : EndpointRequest<List<ChatMessage>> {

    override fun endpoint(): String = "chat/channels/$channelId/messages"

    override suspend fun request(client: HttpClient): List<ChatMessage> {
        val response = client.get(this.url) {
            parameter("limit", limit)
            parameter("since", since)
            parameter("until", until)
        }
        return OsuKDK.json.decodeFromString<List<ChatMessage>>(response.bodyAsText())
    }
}