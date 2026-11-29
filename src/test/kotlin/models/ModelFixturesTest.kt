package models

import com.animekun32.osu.OsuKDK
import com.animekun32.osu.credentials.Auth
import com.animekun32.osu.endpoints.responses.chat.ChatUpdatesResponse
import com.animekun32.osu.enums.Scopes
import com.animekun32.osu.models.chat.ChatChannel
import com.animekun32.osu.models.scores.Score
import com.animekun32.osu.models.seasons.SeasonStats
import com.animekun32.osu.models.teams.TeamExtended
import com.animekun32.osu.models.users.UserCompact
import com.animekun32.osu.models.beatmaps.BeatmapDifficultyAttributes
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Offline tests: they decode fixtures shaped like the osu-web API docs and need no network or credentials.
 */
class ModelFixturesTest {

    private val json = OsuKDK.json

    @Test
    fun `score keeps every mod setting and the newer lazer fields`() {
        val score = json.decodeFromString<Score>(
            """
            {
              "id": 1, "accuracy": 0.98, "best_id": null, "max_combo": 400, "beatmap_id": 75, "build_id": null,
              "classic_total_score": 3000000000, "ended_at": "2026-01-01T00:00:00Z", "has_replay": true,
              "is_perfect_combo": false, "legacy_perfect": false, "legacy_score_id": null, "legacy_total_score": 0,
              "mods": [
                {"acronym": "DT", "settings": {"speed_change": 1.35, "adjust_pitch": true, "some_unknown_setting": "x"}},
                {"acronym": "HD"}
              ],
              "passed": true, "pp": 123.4, "preserve": true, "processed": true, "rank": "S", "ranked": true,
              "ruleset_id": 0, "started_at": "2026-01-01T00:00:00Z",
              "statistics": {"ok": 3, "great": 211, "ignore_hit": 56, "slider_tail_hit": 56},
              "maximum_statistics": {"great": 214, "ignore_hit": 56, "slider_tail_hit": 56},
              "total_score": 951234, "total_score_without_mods": 900000, "type": "solo_score", "user_id": 2,
              "match": {"slot": 1, "team": "red", "pass": true}
            }
            """.trimIndent()
        )

        assertEquals(3_000_000_000L, score.classicTotalScore)
        assertEquals(900_000L, score.totalScoreWithoutMods)
        assertEquals(214, score.maximumStatistics?.great)
        assertNotNull(score.match)

        val dt = score.mods[0]
        assertEquals("DT", dt.acronym)
        assertEquals(1.35f, dt.speedChange)
        assertEquals(true, dt.adjustPitch)
        assertNotNull(dt.setting("some_unknown_setting"))
        assertNull(score.mods[1].settings)
        assertNull(score.mods[1].speedChange)
    }

    @Test
    fun `user compact decodes the newer profile fields`() {
        val user = json.decodeFromString<UserCompact>(
            """
            {
              "id": 2, "username": "peppy", "profile_hue": 42,
              "country": {"code": "AU", "name": "Australia"},
              "kudosu": {"available": 10, "total": 20, "rank": 15},
              "previous_usernames": ["a", "b"],
              "rank_history": {"mode": "osu", "data": [3, 2, 1]},
              "user_achievements": [{"achieved_at": "2020-01-01T00:00:00Z", "achievement_id": 1}],
              "team": {"flag_url": null, "id": 1, "name": "Team A", "short_name": "TA"}
            }
            """.trimIndent()
        )

        assertEquals(42, user.profileHue)
        assertEquals("Australia", user.country?.name)
        assertEquals(15, user.kudosu?.rank)
        assertEquals(listOf("a", "b"), user.previousUsernames)
        assertEquals(listOf(3, 2, 1), user.rankHistory?.data)
        assertEquals(1, user.userAchievements?.single()?.achievementId)
        assertEquals("TA", user.team?.shortName)
    }

    @Test
    fun `season stats decode`() {
        val stats = json.decodeFromString<SeasonStats>(
            """
            {
              "division": {"colour_tier": "gold", "id": 1, "image_url": "https://example.com/gold.png", "name": "Gold", "threshold": 0.5},
              "rank": 5,
              "season": {"end_date": null, "id": 2, "name": "Season 1", "room_count": 3, "ruleset_id": 0,
                         "start_date": "2025-01-01T00:00:00Z", "variant_id": null},
              "total_score": 123456
            }
            """.trimIndent()
        )

        assertEquals("Gold", stats.division.name)
        assertNull(stats.season.endDate)
        assertEquals(123456.0, stats.totalScore)
    }

    @Test
    fun `team extended decodes with leader and statistics`() {
        val team = json.decodeFromString<TeamExtended>(
            """
            {
              "flag_url": null, "id": 1, "name": "Team", "short_name": "TM", "cover_url": null,
              "created_at": "2020-01-01T00:00:00Z", "default_ruleset_id": 0, "description": null,
              "is_open": true, "url": null, "empty_slots": 5,
              "leader": {"id": 2, "username": "peppy"}, "members": [],
              "statistics": {"play_count": 10, "ranked_score": 20, "performance": 30}
            }
            """.trimIndent()
        )

        assertEquals("peppy", team.leader?.username)
        assertEquals(true, team.isOpen)
        assertEquals(30L, team.statistics?.performance)
        assertEquals(5, team.emptySlots)
    }

    @Test
    fun `difficulty attributes decode the newer fields`() {
        val attributes = json.decodeFromString<BeatmapDifficultyAttributes>(
            """
            {
              "star_rating": 6.5, "max_combo": 1000,
              "flashlight_difficulty": 1.5, "reading_difficulty": 2.5,
              "aim_top_weighted_slider_factor": 3.0, "nested_score_per_object": 7.0,
              "rhythm_difficulty_factor": 0.5, "consistency_factor": 0.25
            }
            """.trimIndent()
        )

        assertEquals(1.5f, attributes.flashlightDifficulty)
        assertEquals(2.5f, attributes.readingDifficulty)
        assertEquals(0.5f, attributes.rhythmDifficultyFactor)
        assertEquals(0.25f, attributes.consistencyFactor)
    }

    @Test
    fun `chat channel does not require limit and moderated`() {
        val channel = json.decodeFromString<ChatChannel>("""{"channel_id": 1, "name": "#osu", "type": "PUBLIC"}""")

        assertNull(channel.messageLengthLimit)
        assertNull(channel.moderated)
    }

    @Test
    fun `chat updates decode with large message ids`() {
        val updates = json.decodeFromString<ChatUpdatesResponse>(
            """
            {
              "presence": [{
                "channel_id": 1, "name": "#osu", "type": "PUBLIC", "last_message_id": 9150005005,
                "current_user_attributes": {"can_message": true, "can_message_error": null, "last_read_id": 9150005005}
              }],
              "silences": [{"id": 1, "user_id": 5}]
            }
            """.trimIndent()
        )

        assertEquals(9_150_005_005L, updates.presence?.single()?.lastMessageId)
        assertEquals(true, updates.presence?.single()?.currentUserAttributes?.canMessage)
        assertEquals(5, updates.silences?.single()?.userId)
    }

    @Test
    fun `authorization url contains what osu expects`() {
        val auth = Auth(1, "secret").apply {
            redirectUri = "http://localhost:3914"
            scopes = listOf(Scopes.PUBLIC, Scopes.CHAT_READ)
        }

        val url = auth.authorizationUrl("abc123")

        assertTrue(url.startsWith("https://osu.ppy.sh/oauth/authorize?"))
        assertTrue("client_id=1" in url)
        assertTrue("response_type=code" in url)
        assertTrue("state=abc123" in url)
        assertTrue("chat.read" in url)
    }

    @Test
    fun `authorization url needs a redirect uri`() {
        assertFailsWith<IllegalArgumentException> { Auth(1, "secret").authorizationUrl("x") }
    }
}
