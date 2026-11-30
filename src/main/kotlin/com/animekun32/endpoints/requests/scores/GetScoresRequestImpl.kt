package com.animekun32.endpoints.requests.scores

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.scores.ScoreResponse
import com.animekun32.enums.Ruleset
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
class GetScoresRequestImpl(val mode: Ruleset?, val cursorString: String?) : EndpointRequest<ScoreResponse> {

    override fun endpoint(): String = "scores"

    override suspend fun request(client: HttpClient): ScoreResponse {
        val response = client.get(this.url) {
            parameter("ruleset", mode?.toString()?.lowercase())
            parameter("cursor_string", cursorString)
        }
        return json.decodeFromString<ScoreResponse>(response.bodyAsText())
    }
}