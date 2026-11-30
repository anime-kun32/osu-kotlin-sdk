package com.animekun32.endpoints.requests.user

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.enums.Ruleset
import com.animekun32.enums.ScoreType
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import com.animekun32.models.scores.Score
class GetUserScoresRequestImpl(
    val userId: Int,
    val type: ScoreType?,
    val legacyOnly: Boolean?,
    val includeFails: Boolean?,
    val mode: Ruleset?,
    val offset: Int?,
    val limit: Int?
) : EndpointRequest<List<Score>> {

    override fun endpoint(): String = "users/${userId}/scores/${type.toString().lowercase()}"

    override suspend fun request(client: HttpClient): List<Score> {
        val response = client.get(this.url) {
            parameter("legacy_only", if (legacyOnly == true) 1 else 0)
            parameter("include_fails", if (includeFails == true) 1 else 0)
            parameter("mode", mode?.ruleset)
            parameter("offset", offset)
            parameter("limit", limit)
        }
        return json.decodeFromString<List<Score>>(response.bodyAsText())
    }
}