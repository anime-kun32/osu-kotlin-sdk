package com.animekun32.endpoints.responses.matches

import kotlinx.serialization.Serializable
import com.animekun32.models.matches.Match

@Serializable
data class MatchesResponse(
    val matches: List<Match>,
    val cursorString: String? = null,
    val params: Params,
) {

    @Serializable
    data class Params(
        val limit: Int,
        val sort: String
    )
}