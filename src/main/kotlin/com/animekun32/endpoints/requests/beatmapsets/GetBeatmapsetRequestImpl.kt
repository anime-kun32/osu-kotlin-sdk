package com.animekun32.endpoints.requests.beatmapsets

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import com.animekun32.models.beatmaps.Beatmapset
class GetBeatmapsetRequestImpl(val beatmapsetId: Int) : EndpointRequest<Beatmapset> {

    override fun endpoint(): String = "beatmapsets/${beatmapsetId}"

    override suspend fun request(client: HttpClient): Beatmapset {
        val response = client.get(this.url)
        return json.decodeFromString<Beatmapset>(response.bodyAsText())
    }
}