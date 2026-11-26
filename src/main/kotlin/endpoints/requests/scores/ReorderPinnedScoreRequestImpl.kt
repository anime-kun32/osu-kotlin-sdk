package endpoints.requests.scores

import endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*

class ReorderPinnedScoreRequestImpl(
    val scoreId: Long,
    val afterScoreId: Long?,
    val beforeScoreId: Long?
) : EndpointRequest<Unit> {

    override fun endpoint(): String = "score-pins/$scoreId/reorder"

    override suspend fun request(client: HttpClient) {
        client.post(this.url) {
            parameter("after_score_id", afterScoreId)
            parameter("before_score_id", beforeScoreId)
        }
    }
}
