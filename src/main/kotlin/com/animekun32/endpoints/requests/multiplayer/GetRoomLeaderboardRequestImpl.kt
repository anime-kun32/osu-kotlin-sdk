package com.animekun32.endpoints.requests.multiplayer

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.models.multiplayer.RoomLeaderboard
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*

class GetRoomLeaderboardRequestImpl(
    val roomId: Int,
    val limit: Int?,
    val page: Int?
) : EndpointRequest<RoomLeaderboard> {

    override fun endpoint(): String = "rooms/$roomId/leaderboard"

    override suspend fun request(client: HttpClient): RoomLeaderboard {
        val response = client.get(this.url) {
            parameter("limit", limit)
            parameter("page", page)
        }
        return json.decodeFromString<RoomLeaderboard>(response.bodyAsText())
    }
}
