package com.animekun32.endpoints.requests.comments

import com.animekun32.OsuKDK.Companion.json
import com.animekun32.endpoints.requests.EndpointRequest
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import com.animekun32.models.comments.CommentBundle
class GetCommentRequestImpl(val commentId: Int) : EndpointRequest<CommentBundle> {

    override fun endpoint(): String = "comments/${commentId}"

    override suspend fun request(client: HttpClient): CommentBundle {
        val response = client.get(this.url)
        return json.decodeFromString<CommentBundle>(response.bodyAsText())
    }
}