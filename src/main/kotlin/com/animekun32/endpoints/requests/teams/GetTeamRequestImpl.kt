package com.animekun32.endpoints.requests.teams

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.enums.Ruleset
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import com.animekun32.models.teams.TeamExtended
class GetTeamRequestImpl(val team: String, val mode: Ruleset?) : EndpointRequest<TeamExtended> {

    override fun endpoint(): String = "teams/$team" + (mode?.let { "/${it.ruleset}" } ?: "")

    override suspend fun request(client: HttpClient): TeamExtended {
        val response = client.get(this.url)
        return json.decodeFromString<TeamExtended>(response.bodyAsText())
    }
}
