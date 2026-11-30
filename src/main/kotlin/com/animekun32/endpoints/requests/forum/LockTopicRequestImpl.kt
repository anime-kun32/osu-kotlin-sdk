package com.animekun32.endpoints.requests.forum

import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*

class LockTopicRequestImpl(val topicId: Int, val lock: Boolean) : EndpointRequest<Unit> {

    override fun endpoint(): String = "forums/topics/$topicId/lock"

    override suspend fun request(client: HttpClient) {
        client.post(this.url) {
            parameter("lock", if (lock) 1 else 0)
        }
    }
}
