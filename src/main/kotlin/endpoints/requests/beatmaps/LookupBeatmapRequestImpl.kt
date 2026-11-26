package endpoints.requests.beatmaps

import OsuKDK.Companion.json
import endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import models.beatmaps.Beatmap

class LookupBeatmapRequestImpl(
    val checksum: String?,
    val filename: String?,
    val id: Int?
) : EndpointRequest<Beatmap> {

    override fun endpoint(): String = "beatmaps/lookup"

    override suspend fun request(client: HttpClient): Beatmap {
        val response = client.get(this.url) {
            parameter("checksum", checksum)
            parameter("filename", filename)
            parameter("id", id)
        }
        return json.decodeFromString<Beatmap>(response.bodyAsText())
    }
}
