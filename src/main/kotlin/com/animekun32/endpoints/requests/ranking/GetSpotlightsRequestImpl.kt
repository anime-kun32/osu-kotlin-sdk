package com.animekun32.endpoints.requests.ranking

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.rankings.SpotlightsRankingResponse
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
class GetSpotlightsRequestImpl : EndpointRequest<SpotlightsRankingResponse> {

    override fun endpoint(): String = "spotlights"

    override suspend fun request(client: HttpClient): SpotlightsRankingResponse {
        val response = client.get(this.url)
        return json.decodeFromString<SpotlightsRankingResponse>(response.bodyAsText())
    }
}