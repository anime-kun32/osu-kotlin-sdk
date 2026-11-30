package com.animekun32.endpoints.requests.beatmapsets

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.beatmapsets.SearchBeatmapsetResponse
import com.animekun32.enums.Ruleset
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
class SearchBeatmapsetRequestImpl(
    val cursorString: String?,
    val query: String?,
    val mode: Ruleset?,
    val status: String?,
    val genre: Int?,
    val language: Int?,
    val extra: List<String>?,
    val general: List<String>?,
    val nsfw: Boolean?,
    val played: String?,
    val ranks: List<String>?,
    val sort: String?
) : EndpointRequest<SearchBeatmapsetResponse> {

    override fun endpoint(): String = "beatmapsets/search"

    private fun rulesetId(ruleset: Ruleset): Int = when (ruleset) {
        Ruleset.OSU -> 0
        Ruleset.TAIKO -> 1
        Ruleset.FRUITS -> 2
        Ruleset.MANIA -> 3
    }

    private fun dotted(values: List<String>?): String? =
        values?.takeIf { it.isNotEmpty() }?.joinToString(".")

    override suspend fun request(client: HttpClient): SearchBeatmapsetResponse {
        val response = client.get(this.url) {
            parameter("cursor_string", cursorString)
            parameter("q", query)
            parameter("m", mode?.let { rulesetId(it) })
            parameter("s", status)
            parameter("g", genre)
            parameter("l", language)
            parameter("e", dotted(extra))
            parameter("c", dotted(general))
            parameter("nsfw", nsfw?.let { if (it) 1 else 0 })
            parameter("played", played)
            parameter("r", dotted(ranks))
            parameter("sort", sort)
        }
        return json.decodeFromString<SearchBeatmapsetResponse>(response.bodyAsText())
    }
}
