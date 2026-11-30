package com.animekun32.endpoints.requests.chat

import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import com.animekun32.models.chat.ChatChannel
import com.animekun32.OsuKDK

class GetChannelListRequestImpl : EndpointRequest<List<ChatChannel>> {

    override fun endpoint(): String = "chat/channels"

    override suspend fun request(client: HttpClient): List<ChatChannel> {
        val response = client.get(this.url)
        return OsuKDK.json.decodeFromString<List<ChatChannel>>(response.bodyAsText())
    }
}