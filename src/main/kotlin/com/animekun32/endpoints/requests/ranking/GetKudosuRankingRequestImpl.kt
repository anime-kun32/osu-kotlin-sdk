package com.animekun32.endpoints.requests.ranking

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.rankings.KudosuRankingResponse
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
class GetKudosuRankingRequestImpl(val page: Int?) : EndpointRequest<KudosuRankingResponse> {

    override fun endpoint(): String = "rankings/kudosu"

    override suspend fun request(client: HttpClient): KudosuRankingResponse {
        val response = client.get(this.url) {
            parameter("page", page)
        }
        return json.decodeFromString<KudosuRankingResponse>(response.bodyAsText())
    }
}