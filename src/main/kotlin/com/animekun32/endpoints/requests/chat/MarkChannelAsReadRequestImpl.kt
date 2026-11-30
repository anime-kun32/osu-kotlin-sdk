package com.animekun32.endpoints.requests.chat

import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*

class MarkChannelAsReadRequestImpl(val channelId: Int, val messageId: Long) : EndpointRequest<Unit> {

    override fun endpoint(): String = "chat/channels/$channelId/mark-as-read/$messageId"

    override suspend fun request(client: HttpClient) {
        client.put(this.url)
    }
}
