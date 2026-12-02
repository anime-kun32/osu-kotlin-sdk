package com.animekun32.endpoints.requests.multiplayer

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.models.multiplayer.Room
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*

class GetRoomRequestImpl(val roomId: Int) : EndpointRequest<Room> {

    override fun endpoint(): String = "rooms/$roomId"

    override suspend fun request(client: HttpClient): Room {
        val response = client.get(this.url)
        return json.decodeFromString<Room>(response.bodyAsText())
    }
}
