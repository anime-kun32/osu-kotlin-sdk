package com.animekun32.endpoints.responses.matches

import kotlinx.serialization.Serializable
import com.animekun32.models.matches.Match
import com.animekun32.models.matches.MatchEvent
import com.animekun32.models.users.User

@Serializable
data class MatchResponse(
    val match: Match,
    val events: List<MatchEvent>,
    val users: List<User>,
    val firstEventId: Long,
    val latestEventId: Long
)