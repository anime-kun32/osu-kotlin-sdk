package com.animekun32.endpoints.requests.news

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import com.animekun32.models.news.NewsPost
class GetNewsPostRequestImpl(
    val slug: String,
    val key: String?
) : EndpointRequest<NewsPost> {

    override fun endpoint(): String = "news/${slug}"

    override suspend fun request(client: HttpClient): NewsPost {
        val response = client.get(this.url) {
            parameter("key", key)
        }
        return json.decodeFromString<NewsPost>(response.bodyAsText())
    }
}