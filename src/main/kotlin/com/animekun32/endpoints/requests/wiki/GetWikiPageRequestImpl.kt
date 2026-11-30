package com.animekun32.endpoints.requests.wiki

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import com.animekun32.models.wiki.WikiPage
class GetWikiPageRequestImpl(
    val locale: String,
    val path: String
) : EndpointRequest<WikiPage> {

    override fun endpoint(): String = "wiki/${locale}/${path}"

    override suspend fun request(client: HttpClient): WikiPage {
        val response = client.get(this.url)
        return json.decodeFromString<WikiPage>(response.bodyAsText())
    }
}