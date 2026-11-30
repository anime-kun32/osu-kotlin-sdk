package com.animekun32.endpoints.requests.user

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.enums.Ruleset
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import com.animekun32.models.users.User
class GetOwnDataRequestImpl(val ruleSet: Ruleset?) : EndpointRequest<User> {

    override fun endpoint(): String = "me/${ruleSet?.name?.lowercase()}"

    override suspend fun request(client: HttpClient): User {
        val response = client.get(this.url)
        return json.decodeFromString<User>(response.bodyAsText())
    }
}