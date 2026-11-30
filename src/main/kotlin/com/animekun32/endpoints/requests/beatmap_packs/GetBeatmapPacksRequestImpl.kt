package com.animekun32.endpoints.requests.beatmap_packs

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.beatmap_pack.BeatmapPackResponse
import com.animekun32.enums.BeatmapPackType
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
class GetBeatmapPacksRequestImpl(val type: BeatmapPackType?, val cursor: String?) : EndpointRequest<BeatmapPackResponse> {

    override fun endpoint(): String = "beatmaps/packs"

    override suspend fun request(client: HttpClient): BeatmapPackResponse {
        val response = client.get(this.url) {
            parameter("type", type.toString().lowercase())
            parameter("cursor_string", cursor)
        }
        return json.decodeFromString<BeatmapPackResponse>(response.bodyAsText())
    }
}