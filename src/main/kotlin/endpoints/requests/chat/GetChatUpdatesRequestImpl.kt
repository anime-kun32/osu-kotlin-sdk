package endpoints.requests.chat

import OsuKDK
import endpoints.requests.EndpointRequest
import endpoints.responses.chat.ChatUpdatesResponse
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*

class GetChatUpdatesRequestImpl(
    val historySince: Int?,
    val since: Long?,
    val includes: List<String>?
) : EndpointRequest<ChatUpdatesResponse> {

    override fun endpoint(): String = "chat/updates"

    override suspend fun request(client: HttpClient): ChatUpdatesResponse {
        val response = client.get(this.url) {
            parameter("history_since", historySince)
            parameter("since", since)
            includes?.forEach { parameter("includes[]", it) }
        }
        return OsuKDK.json.decodeFromString<ChatUpdatesResponse>(response.bodyAsText())
    }
}
