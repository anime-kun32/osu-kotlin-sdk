package com.animekun32.endpoints.requests.user

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.users.UsersResponse
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
class GetUsersRequestImpl(val ids: List<String>, val includeVariantStatistics: Boolean?) : EndpointRequest<UsersResponse> {

    override fun endpoint(): String = "users/"

    override suspend fun request(client: HttpClient): UsersResponse {
        val response = client.get(this.url) {
            ids.forEach { parameter("ids[]", it) }
            parameter("include_variant_statistics", includeVariantStatistics)
        }
        return json.decodeFromString<UsersResponse>(response.bodyAsText())
    }
}