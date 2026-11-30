package com.animekun32.endpoints.requests.changelog

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import com.animekun32.models.changelog.Build
class GetChangelogBuildRequestImpl(val stream: String, val build: String) : EndpointRequest<Build> {

    override fun endpoint(): String = "changelog/${stream}/${build}"

    override suspend fun request(client: HttpClient): Build {
        val response = client.get(this.url) {
            parameter("stream", stream)
            parameter("build", build)
        }
        return json.decodeFromString<Build>(response.bodyAsText())
    }
}