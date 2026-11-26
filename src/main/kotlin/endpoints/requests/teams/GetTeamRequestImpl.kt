package endpoints.requests.teams

import OsuKDK.Companion.json
import endpoints.requests.EndpointRequest
import enums.Ruleset
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import models.teams.TeamExtended

class GetTeamRequestImpl(val team: String, val mode: Ruleset?) : EndpointRequest<TeamExtended> {

    override fun endpoint(): String = "teams/$team" + (mode?.let { "/${it.ruleset}" } ?: "")

    override suspend fun request(client: HttpClient): TeamExtended {
        val response = client.get(this.url)
        return json.decodeFromString<TeamExtended>(response.bodyAsText())
    }
}
