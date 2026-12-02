package com.animekun32.endpoints.requests.multiplayer

import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.models.multiplayer.DailyChallenge
import io.ktor.client.*

class GetDailyChallengesRequestImpl(val limit: Int) : EndpointRequest<List<DailyChallenge>> {

    override fun endpoint(): String = "rooms"

    override suspend fun request(client: HttpClient): List<DailyChallenge> =
        GetMultiplayerRoomsRequestImpl(limit.coerceIn(1, 500), "all", null, "ended", "playlists", "daily_challenge")
            .request(client)
            .map { DailyChallenge(it) }
}
