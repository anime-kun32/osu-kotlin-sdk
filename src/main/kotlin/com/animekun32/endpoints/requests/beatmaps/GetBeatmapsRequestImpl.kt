package com.animekun32.endpoints.requests.beatmaps

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.beatmaps.BeatmapsResponse
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
class GetBeatmapsRequestImpl(val ids: List<Int>?) : EndpointRequest<BeatmapsResponse> {

    override fun endpoint(): String = "beatmaps"

    override suspend fun request(client: HttpClient): BeatmapsResponse {
        val response = client.get(this.url) {
            ids?.forEach { parameter("ids[]", it) }
        }
        return json.decodeFromString<BeatmapsResponse>(response.bodyAsText())
    }
}