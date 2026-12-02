package com.animekun32.models.multiplayer

import com.animekun32.models.beatmaps.Beatmap
import com.animekun32.models.beatmaps.Beatmapset
import com.animekun32.models.scores.Mod
import java.time.Duration
import java.time.Instant
import java.time.LocalDate
import java.time.OffsetDateTime
import java.time.ZoneOffset

/**
 * A Daily Challenge: the room osu! creates every day, with one beatmap everybody plays.
 *
 * It wraps the [room] and adds what you usually want: when it starts and ends, the beatmap,
 * and time left. All times are UTC. The [date] is the UTC date of [startsAt], which is how
 * osu! itself identifies a challenge.
 *
 * The time helpers use `java.time`. On Android that needs API 26+ or core library desugaring.
 */
data class DailyChallenge(
    val room: Room,
    /** Only present when it was requested with `withLeaderboard = true`. */
    val leaderboard: RoomLeaderboard? = null
) {

    val id: Int get() = room.id
    val name: String get() = room.name

    /** When the challenge opens (osu! opens it a few minutes after midnight UTC). */
    val startsAt: Instant by lazy { parseInstant(room.startsAt, "starts_at") }

    /** When the challenge closes (midnight UTC at the end of the day). */
    val endsAt: Instant by lazy { parseInstant(room.endsAt, "ends_at") }

    /** The challenge's UTC date. */
    val localDate: LocalDate get() = startsAt.atOffset(ZoneOffset.UTC).toLocalDate()

    /** The challenge's UTC date as `yyyy-MM-dd`, for example `2026-12-01`. */
    val date: String get() = localDate.toString()

    /** How long the challenge is open (about 24 hours). */
    val duration: Duration get() = Duration.between(startsAt, endsAt)

    val startsAtEpochMillis: Long get() = startsAt.toEpochMilli()
    val endsAtEpochMillis: Long get() = endsAt.toEpochMilli()

    fun hasStarted(now: Instant = Instant.now()): Boolean = !now.isBefore(startsAt)
    fun hasEnded(now: Instant = Instant.now()): Boolean = !now.isBefore(endsAt)

    /** `true` while players can still submit scores. */
    fun isActive(now: Instant = Instant.now()): Boolean = hasStarted(now) && !hasEnded(now)

    /** Time left until [endsAt], or [Duration.ZERO] once it has ended. */
    fun timeRemaining(now: Instant = Instant.now()): Duration =
        if (hasEnded(now)) Duration.ZERO else Duration.between(now, endsAt)

    /** Time until [startsAt], or [Duration.ZERO] once it has started. */
    fun timeUntilStart(now: Instant = Instant.now()): Duration =
        if (hasStarted(now)) Duration.ZERO else Duration.between(now, startsAt)

    /** The challenge's beatmap entry (rules, mods). */
    val playlistItem: PlaylistItem? get() = room.currentPlaylistItem ?: room.playlist?.firstOrNull()
    val playlistItemId: Int? get() = playlistItem?.id
    val beatmapId: Int? get() = playlistItem?.beatmapId
    val beatmap: Beatmap? get() = playlistItem?.beatmap
    val beatmapset: Beatmapset? get() = beatmap?.beatmapset
    val title: String? get() = beatmapset?.title
    val artist: String? get() = beatmapset?.artist
    val difficultyName: String? get() = beatmap?.version
    val starRating: Float? get() = beatmap?.difficultyRating
    val rulesetId: Int? get() = playlistItem?.rulesetId
    val requiredMods: List<Mod> get() = playlistItem?.requiredMods.orEmpty()
    val allowedMods: List<Mod> get() = playlistItem?.allowedMods.orEmpty()
    val freestyle: Boolean get() = playlistItem?.freestyle ?: false

    val participantCount: Int? get() = room.participantCount
    val channelId: Int? get() = room.channelId

    /** The room's page on osu!. */
    val url: String get() = "https://osu.ppy.sh/multiplayer/rooms/${room.id}"

    private fun parseInstant(value: String?, field: String): Instant {
        requireNotNull(value) { "Room ${room.id} has no $field, so it is not a scheduled daily challenge" }
        return OffsetDateTime.parse(value).toInstant()
    }
}

/** Date helpers that need no `java.time`, used to work out how many rooms to ask osu! for. */
internal object IsoDate {
    private val shape = Regex("""^\d{4}-\d{2}-\d{2}$""")

    /** Days since 1970-01-01 for `yyyy-MM-dd`, or `null` if it isn't a valid-looking date. */
    fun epochDay(date: String): Long? {
        if (!shape.matches(date)) return null
        val year = date.substring(0, 4).toInt()
        val month = date.substring(5, 7).toInt()
        val day = date.substring(8, 10).toInt()
        if (month !in 1..12 || day !in 1..31) return null
        val y = if (month <= 2) year - 1 else year
        val era = (if (y >= 0) y else y - 399) / 400
        val yoe = y - era * 400
        val doy = (153 * (if (month > 2) month - 3 else month + 9) + 2) / 5 + day - 1
        val doe = yoe * 365 + yoe / 4 - yoe / 100 + doy
        return era * 146097L + doe - 719468L
    }

    fun todayEpochDay(): Long = System.currentTimeMillis() / 86_400_000L
}
