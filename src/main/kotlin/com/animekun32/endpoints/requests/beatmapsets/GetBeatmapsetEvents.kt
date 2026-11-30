package com.animekun32.endpoints.requests.beatmapsets

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.beatmapsets.BeatmapsetEventsResponse
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
class GetBeatmapsetEvents : EndpointRequest<BeatmapsetEventsResponse> {

    override fun endpoint(): String = "beatmapsets/events"

    override suspend fun request(client: HttpClient): BeatmapsetEventsResponse {
        val response = client.get(this.url)
        return json.decodeFromString<BeatmapsetEventsResponse>(response.bodyAsText())
    }
}