package com.animekun32.endpoints.requests.forum

import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.enums.TopicPinType
import io.ktor.client.*
import io.ktor.client.request.*

class PinTopicRequestImpl(val topicId: Int, val pin: TopicPinType) : EndpointRequest<Unit> {

    override fun endpoint(): String = "forums/topics/$topicId/pin"

    override suspend fun request(client: HttpClient) {
        client.post(this.url) {
            parameter("pin", pin.value)
        }
    }
}
