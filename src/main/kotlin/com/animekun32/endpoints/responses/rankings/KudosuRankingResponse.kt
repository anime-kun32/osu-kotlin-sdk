package com.animekun32.endpoints.responses.rankings

import kotlinx.serialization.Serializable
import com.animekun32.models.users.User

@Serializable
data class KudosuRankingResponse(
    val ranking: List<User>
)