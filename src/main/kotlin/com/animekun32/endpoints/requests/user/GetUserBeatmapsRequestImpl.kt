package com.animekun32.endpoints.requests.user

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.enums.BeatmapPlaycountType
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import com.animekun32.models.beatmaps.BeatmapPlayCount
import com.animekun32.models.beatmaps.Beatmapset
class GetUserBeatmapsRequestImpl(
    val userId: Int,
    val type: BeatmapPlaycountType,
    val offset: Int?,
    val limit: Int?
) : EndpointRequest<List<BeatmapPlayCount>> {

    override fun endpoint(): String = "users/${userId}/beatmapsets/${type.toString().lowercase()}"

    override suspend fun request(client: HttpClient): List<BeatmapPlayCount> {
        val response = client.get(this.url) {
            parameter("offset", offset)
            parameter("limit", limit)
        }

        return when (type) {
            BeatmapPlaycountType.MOST_PLAYED -> json.decodeFromString<List<BeatmapPlayCount>>(response.bodyAsText())
            else -> {
                json.decodeFromString<List<Beatmapset>>(response.bodyAsText()).map { BeatmapPlayCount(beatmapset = it) }
            }
        }
    }
}