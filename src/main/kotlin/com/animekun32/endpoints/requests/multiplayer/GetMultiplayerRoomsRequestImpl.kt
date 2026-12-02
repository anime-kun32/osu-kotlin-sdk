package com.animekun32.endpoints.requests.multiplayer

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import com.animekun32.models.multiplayer.Room

class GetMultiplayerRoomsRequestImpl(
    val limit: Int?,
    val mode: String?,
    val seasonId: String?,
    val sort: String?,
    val typeGroup: String?,
    val category: String? = null
) : EndpointRequest<List<Room>> {

    override fun endpoint(): String = "rooms"

    override suspend fun request(client: HttpClient): List<Room> {
        val response = client.get(this.url) {
            parameter("limit", limit)
            parameter("mode", mode)
            parameter("season_id", seasonId)
            parameter("sort", sort)
            parameter("type_group", typeGroup)
            parameter("category", category)
        }
        return json.decodeFromString<List<Room>>(response.bodyAsText())
    }
}
