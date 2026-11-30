package com.animekun32.endpoints.requests.beatmapset_discussions

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.endpoints.responses.beatmapset_discussions.BeatmapsetDiscussionVotesResponse
import com.animekun32.enums.Sort
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
class GetBeatmapsetDiscussionVotesRequestImpl(
    val beatmapsetDiscussionId: String?,
    val limit: Int?,
    val page: Int?,
    val receiver: String?,
    val score: String?,
    val sort: Sort?,
    val userId: String?,
    val withDeleted: String?
) : EndpointRequest<BeatmapsetDiscussionVotesResponse> {

    override fun endpoint(): String = "beatmapsets/discussions/votes"

    override suspend fun request(client: HttpClient): BeatmapsetDiscussionVotesResponse {
        val response = client.get(this.url) {
            parameter("beatmapset_discussion_id", beatmapsetDiscussionId)
            parameter("limit", limit)
            parameter("page", page)
            parameter("receiver", receiver)
            parameter("score", score)
            parameter("sort", sort)
            parameter("user", userId)
            parameter("with_delete", withDeleted)
        }
        return json.decodeFromString<BeatmapsetDiscussionVotesResponse>(response.bodyAsText())
    }
}