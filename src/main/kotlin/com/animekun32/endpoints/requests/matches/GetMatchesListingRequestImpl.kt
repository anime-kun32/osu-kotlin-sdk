package com.animekun32.endpoints.requests.matches

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.matches.MatchesResponse
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
class GetMatchesListingRequestImpl(
    val limit: Int?,
    val sort: String?,
    val cursorString: String?
) : EndpointRequest<MatchesResponse> {

    override fun endpoint(): String = "matches"

    override suspend fun request(client: HttpClient): MatchesResponse {
        val response = client.get(this.url) {
            parameter("limit", limit)
            parameter("sort", sort)
            parameter("cursor_string", cursorString)
        }
        return json.decodeFromString<MatchesResponse>(response.bodyAsText())
    }
}