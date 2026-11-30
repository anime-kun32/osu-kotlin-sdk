package com.animekun32.endpoints.requests.beatmaps

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import com.animekun32.models.beatmaps.Beatmap
class GetBeatmapRequestImpl(val beatmapId: Int) : EndpointRequest<Beatmap> {

    override fun endpoint(): String = "beatmaps/${beatmapId}"

    override suspend fun request(client: HttpClient): Beatmap {
        val response = client.get(this.url)
        return json.decodeFromString(response.bodyAsText())
    }
}