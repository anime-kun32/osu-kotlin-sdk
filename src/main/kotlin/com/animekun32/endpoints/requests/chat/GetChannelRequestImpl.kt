package com.animekun32.endpoints.requests.chat

import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.chat.GetChannelResponse
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import com.animekun32.OsuKDK

class GetChannelRequestImpl(val channelId: Int) : EndpointRequest<GetChannelResponse> {

    override fun endpoint(): String = "chat/channels/$channelId"

    override suspend fun request(client: HttpClient): GetChannelResponse {
        val response = client.get(this.url)
        return OsuKDK.json.decodeFromString<GetChannelResponse>(response.bodyAsText())
    }
}