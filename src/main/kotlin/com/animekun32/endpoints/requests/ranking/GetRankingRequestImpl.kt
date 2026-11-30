package com.animekun32.endpoints.requests.ranking

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.enums.Ruleset
import com.animekun32.enums.RankingType
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import com.animekun32.models.rankings.Rankings
class GetRankingRequestImpl(
    val rankingType: RankingType,
    val mode: Ruleset,
    val country: String?,
    val cursor: Rankings.Cursor?,
    val filter: String?,
    val spotlight: String?,
    val variant: String?
) : EndpointRequest<Rankings> {

    override fun endpoint(): String = "rankings/${mode.ruleset}/${rankingType.type}"

    override suspend fun request(client: HttpClient): Rankings {
        val response = client.get(this.url) {
            parameter("country", country)
            parameter("cursor", cursor)
            parameter("filter", filter)
            parameter("spotlight", spotlight)
            parameter("variant", variant)
        }
        return json.decodeFromString<Rankings>(response.bodyAsText())
    }
}