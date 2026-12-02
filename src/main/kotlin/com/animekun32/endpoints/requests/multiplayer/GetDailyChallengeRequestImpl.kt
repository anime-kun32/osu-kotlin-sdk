package com.animekun32.endpoints.requests.multiplayer

import com.animekun32.endpoints.requests.EndpointRequest
import com.animekun32.models.multiplayer.DailyChallenge
import com.animekun32.models.multiplayer.IsoDate
import com.animekun32.models.multiplayer.Room
import io.ktor.client.*

/**
 * Finds a daily challenge with `GET rooms?category=daily_challenge`, so only the rooms needed are downloaded.
 */
class GetDailyChallengeRequestImpl(
    val date: String?,
    val withLeaderboard: Boolean,
    val leaderboardLimit: Int?
) : EndpointRequest<DailyChallenge?> {

    override fun endpoint(): String = "rooms"

    override suspend fun request(client: HttpClient): DailyChallenge? {
        val room = (if (date == null) findCurrent(client) else findByDate(client, date)) ?: return null
        val leaderboard = if (withLeaderboard) {
            GetRoomLeaderboardRequestImpl(room.id, leaderboardLimit, null).request(client)
        } else null
        return DailyChallenge(room, leaderboard)
    }

    private suspend fun rooms(client: HttpClient, mode: String, limit: Int): List<Room> =
        GetMultiplayerRoomsRequestImpl(limit, mode, null, "ended", "playlists", "daily_challenge").request(client)

    /** The open challenge, or the most recent one in the few minutes between two challenges. */
    private suspend fun findCurrent(client: HttpClient): Room? =
        rooms(client, "active", 1).firstOrNull() ?: rooms(client, "all", 1).firstOrNull()

    private suspend fun findByDate(client: HttpClient, date: String): Room? {
        val target = IsoDate.epochDay(date)
            ?: throw IllegalArgumentException("date must look like 2026-12-01, got '$date'")
        val daysBack = IsoDate.todayEpochDay() - target
        if (daysBack < -1) return null // more than a day in the future
        // Newest first, one room per day: ask for just enough rooms to reach that day.
        val count = (daysBack + 3).coerceIn(1L, 500L).toInt()
        return rooms(client, "all", count).firstOrNull { it.startsAt?.startsWith(date) == true }
    }
}
