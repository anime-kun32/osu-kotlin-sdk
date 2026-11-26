package endpoints.requests.scores

import endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*

class PinScoreRequestImpl(val scoreId: Long) : EndpointRequest<Unit> {

    override fun endpoint(): String = "score-pins/$scoreId"

    override suspend fun request(client: HttpClient) {
        client.put(this.url)
    }
}
