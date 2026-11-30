package com.animekun32.endpoints.requests.beatmaps

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.beatmaps.UserBeatmapsScoresResponse
import com.animekun32.enums.Ruleset
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
class GetUserBeatmapScoresRequestImpl(
    val beatmapId: Int,
    val userId: Int,
    val legacyOnly: Boolean?,
    val mode: Ruleset?
) : EndpointRequest<UserBeatmapsScoresResponse> {

    override fun endpoint(): String = "beatmaps/${beatmapId}/scores/users/${userId}/all"

    override suspend fun request(client: HttpClient): UserBeatmapsScoresResponse {
        val response = client.get(this.url) {
            parameter("legacy_only", if (legacyOnly == true) 1 else 0)
            parameter("mode", mode?.ruleset)
        }
        return json.decodeFromString<UserBeatmapsScoresResponse>(response.bodyAsText())
    }
}