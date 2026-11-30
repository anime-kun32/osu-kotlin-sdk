package com.animekun32.endpoints.requests.beatmaps

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.enums.Ruleset
import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.statement.bodyAsText
import com.animekun32.models.beatmaps.BeatmapUserScore
class GetUserBeatmapScoreRequestImpl(
    val beatmapId: Int,
    val userId: Int,
    val legacyOnly: Boolean?,
    val mode: Ruleset?,
    val mods: String?
) : EndpointRequest<BeatmapUserScore> {

    override fun endpoint(): String = "beatmaps/${beatmapId}/scores/users/${userId}"

    override suspend fun request(client: HttpClient): BeatmapUserScore {
        val response = client.get(this.url) {
            parameter("legacy_only", if (legacyOnly == true) 1 else 0)
            parameter("mode", mode?.ruleset)
            // TODO: parameter("mods", mods)
        }
        return json.decodeFromString<BeatmapUserScore>(response.bodyAsText())
    }
}