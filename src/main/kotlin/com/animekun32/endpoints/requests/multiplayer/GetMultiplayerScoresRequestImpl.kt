package com.animekun32.endpoints.requests.multiplayer

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import com.animekun32.models.multiplayer.MultiplayerScores
class GetMultiplayerScoresRequestImpl(
    val roomId: Int,
    val playlistId: Int,
    val limit: Int?,
    val sort: String?,
    val cursorString: String?
) : EndpointRequest<MultiplayerScores> {

    override fun endpoint(): String = "rooms/${roomId}/playlist/${playlistId}/scores"

    override suspend fun request(client: HttpClient): MultiplayerScores {
        val response = client.get(this.url) {
            parameter("limit", limit)
            parameter("sort", sort)
            parameter("cursor_string", cursorString)
        }
        return json.decodeFromString<MultiplayerScores>(response.bodyAsText())
    }
}