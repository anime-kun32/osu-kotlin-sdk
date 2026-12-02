package com.animekun32.models

import com.animekun32.OsuKDK
import com.animekun32.models.multiplayer.DailyChallenge
import com.animekun32.models.multiplayer.IsoDate
import com.animekun32.models.multiplayer.Room
import com.animekun32.models.multiplayer.RoomLeaderboard
import java.time.Duration
import java.time.Instant
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Offline tests. The room below is a real daily challenge room (trimmed) from the osu! API, so they need no network.
 */
class DailyChallengeTest {

    private val json = OsuKDK.json

    private val roomJson = """
{
  "id": 5182883,
  "name": "Daily Challenge: Dec 1, 2026",
  "description": null,
  "category": "daily_challenge",
  "status": "idle",
  "type": "playlists",
  "user_id": 3,
  "starts_at": "2026-12-01T00:05:00Z",
  "ends_at": "2026-12-02T00:00:00Z",
  "max_attempts": null,
  "max_participants": null,
  "participant_count": 3575,
  "channel_id": 65878107,
  "active": true,
  "has_password": false,
  "queue_mode": "host_only",
  "auto_skip": false,
  "pinned": false,
  "current_playlist_item": {
    "id": 57686697,
    "room_id": 5182883,
    "beatmap_id": 5359834,
    "created_at": "2026-12-01T00:05:03Z",
    "ruleset_id": 0,
    "allowed_mods": [
      {
        "acronym": "EZ",
        "settings": {}
      },
      {
        "acronym": "NF",
        "settings": {}
      }
    ],
    "required_mods": [],
    "freestyle": false,
    "expired": false,
    "owner_id": 3,
    "playlist_order": null,
    "played_at": null,
    "beatmap": {
      "beatmapset_id": 2453179,
      "difficulty_rating": 5.82654,
      "id": 5359834,
      "lazer_only": false,
      "mode": "osu",
      "status": "ranked",
      "total_length": 351,
      "user_id": 30730829,
      "version": "Extra",
      "beatmapset": {
        "anime_cover": false,
        "artist": "Boxplot",
        "artist_unicode": "Boxplot",
        "covers": {
          "cover": "https://assets.ppy.sh/beatmaps/2453179/covers/cover.jpg?1764518095",
          "cover@2x": "https://assets.ppy.sh/beatmaps/2453179/covers/cover@2x.jpg?1764518095",
          "card": "https://assets.ppy.sh/beatmaps/2453179/covers/card.jpg?1764518095",
          "card@2x": "https://assets.ppy.sh/beatmaps/2453179/covers/card@2x.jpg?1764518095",
          "list": "https://assets.ppy.sh/beatmaps/2453179/covers/list.jpg?1764518095",
          "list@2x": "https://assets.ppy.sh/beatmaps/2453179/covers/list@2x.jpg?1764518095",
          "slimcover": "https://assets.ppy.sh/beatmaps/2453179/covers/slimcover.jpg?1764518095",
          "slimcover@2x": "https://assets.ppy.sh/beatmaps/2453179/covers/slimcover@2x.jpg?1764518095"
        },
        "creator": "mapping",
        "favourite_count": 115,
        "genre_id": 10,
        "hype": null,
        "id": 2453179,
        "language_id": 5,
        "nsfw": false,
        "offset": 0,
        "play_count": 15279,
        "preview_url": "https://b.ppy.sh/preview/2453179.mp3",
        "source": "",
        "spotlight": false,
        "status": "ranked",
        "title": "First Blush",
        "title_unicode": "First Blush",
        "track_id": 4011,
        "user_id": 30730829,
        "video": false
      }
    }
  },
  "difficulty_range": {
    "max": 5.82654,
    "min": 5.82654
  },
  "host": {
    "avatar_url": "https://a.ppy.sh/3?1528948612.png",
    "country_code": "SH",
    "default_group": "bot",
    "id": 3,
    "is_active": false,
    "is_bot": true,
    "is_deleted": false,
    "is_online": false,
    "is_supporter": false,
    "last_visit": "2025-11-25T22:19:31Z",
    "pm_friends_only": false,
    "profile_colour": "#e45678",
    "profile_hue": null,
    "username": "BanchoBot",
    "country": {
      "code": "SH",
      "name": "Saint Helena"
    }
  },
  "playlist_item_stats": {
    "count_active": 1,
    "count_total": 1,
    "ruleset_ids": [
      0
    ]
  },
  "recent_participants": [
    {
      "avatar_url": "https://a.ppy.sh/36151771?1789506702.jpeg",
      "country_code": "FI",
      "default_group": "default",
      "id": 36151771,
      "is_active": true,
      "is_bot": false,
      "is_deleted": false,
      "is_online": true,
      "is_supporter": false,
      "last_visit": "2026-12-01T17:18:55Z",
      "pm_friends_only": true,
      "profile_colour": null,
      "profile_hue": null,
      "username": "Janette_UwU"
    }
  ]
}
    """.trimIndent()

    private val room get() = json.decodeFromString<Room>(roomJson)

    @Test
    fun `a daily challenge room decodes with its participant count`() {
        assertEquals("daily_challenge", room.category)
        assertEquals(3575, room.participantCount)
        assertNotNull(room.currentPlaylistItem)
    }

    @Test
    fun `daily challenge exposes the date and the end time`() {
        val challenge = DailyChallenge(room)

        assertEquals("2026-12-01", challenge.date)
        assertEquals(Instant.parse("2026-12-01T00:05:00Z"), challenge.startsAt)
        assertEquals(Instant.parse("2026-12-02T00:00:00Z"), challenge.endsAt)
        assertEquals(5359834, challenge.beatmapId)
        assertEquals(57686697, challenge.playlistItemId)
        assertEquals("https://osu.ppy.sh/multiplayer/rooms/5182883", challenge.url)
    }

    @Test
    fun `daily challenge time helpers follow the clock you pass in`() {
        val challenge = DailyChallenge(room)
        val end = challenge.endsAt

        assertTrue(challenge.isActive(end.minusSeconds(3600)))
        assertEquals(Duration.ofHours(1), challenge.timeRemaining(end.minusSeconds(3600)))
        assertTrue(challenge.hasEnded(end))
        assertFalse(challenge.isActive(end))
        assertEquals(Duration.ZERO, challenge.timeRemaining(end.plusSeconds(10)))
        assertFalse(challenge.isActive(challenge.startsAt.minusSeconds(1)))
    }

    @Test
    fun `getRoom response without the list only fields decodes`() {
        val shown = json.decodeFromString<Room>(
            """
{
  "id": 5182883,
  "name": "Daily Challenge: Dec 1, 2026",
  "description": null,
  "category": "daily_challenge",
  "status": "idle",
  "type": "playlists",
  "user_id": 3,
  "starts_at": "2026-12-01T00:05:00Z",
  "ends_at": "2026-12-02T00:00:00Z",
  "max_attempts": null,
  "max_participants": null,
  "participant_count": 3575,
  "channel_id": 65878107,
  "active": true,
  "has_password": false,
  "queue_mode": "host_only",
  "auto_skip": false,
  "pinned": false,
  "host": {
    "avatar_url": "https://a.ppy.sh/3?1528948612.png",
    "country_code": "SH",
    "default_group": "bot",
    "id": 3,
    "is_active": false,
    "is_bot": true,
    "is_deleted": false,
    "is_online": false,
    "is_supporter": false,
    "last_visit": "2025-11-25T22:19:31Z",
    "pm_friends_only": false,
    "profile_colour": "#e45678",
    "profile_hue": null,
    "username": "BanchoBot",
    "country": {
      "code": "SH",
      "name": "Saint Helena"
    }
  },
  "recent_participants": [
    {
      "avatar_url": "https://a.ppy.sh/36151771?1789506702.jpeg",
      "country_code": "FI",
      "default_group": "default",
      "id": 36151771,
      "is_active": true,
      "is_bot": false,
      "is_deleted": false,
      "is_online": true,
      "is_supporter": false,
      "last_visit": "2026-12-01T17:18:55Z",
      "pm_friends_only": true,
      "profile_colour": null,
      "profile_hue": null,
      "username": "Janette_UwU"
    }
  ],
  "playlist": [
    {
      "id": 57686697,
      "room_id": 5182883,
      "beatmap_id": 5359834,
      "created_at": "2026-12-01T00:05:03Z",
      "ruleset_id": 0,
      "allowed_mods": [
        {
          "acronym": "EZ",
          "settings": {}
        },
        {
          "acronym": "NF",
          "settings": {}
        }
      ],
      "required_mods": [],
      "freestyle": false,
      "expired": false,
      "owner_id": 3,
      "playlist_order": null,
      "played_at": null,
      "beatmap": {
        "beatmapset_id": 2453179,
        "difficulty_rating": 5.82654,
        "id": 5359834,
        "lazer_only": false,
        "mode": "osu",
        "status": "ranked",
        "total_length": 351,
        "user_id": 30730829,
        "version": "Extra",
        "beatmapset": {
          "anime_cover": false,
          "artist": "Boxplot",
          "artist_unicode": "Boxplot",
          "covers": {
            "cover": "https://assets.ppy.sh/beatmaps/2453179/covers/cover.jpg?1764518095",
            "cover@2x": "https://assets.ppy.sh/beatmaps/2453179/covers/cover@2x.jpg?1764518095",
            "card": "https://assets.ppy.sh/beatmaps/2453179/covers/card.jpg?1764518095",
            "card@2x": "https://assets.ppy.sh/beatmaps/2453179/covers/card@2x.jpg?1764518095",
            "list": "https://assets.ppy.sh/beatmaps/2453179/covers/list.jpg?1764518095",
            "list@2x": "https://assets.ppy.sh/beatmaps/2453179/covers/list@2x.jpg?1764518095",
            "slimcover": "https://assets.ppy.sh/beatmaps/2453179/covers/slimcover.jpg?1764518095",
            "slimcover@2x": "https://assets.ppy.sh/beatmaps/2453179/covers/slimcover@2x.jpg?1764518095"
          },
          "creator": "mapping",
          "favourite_count": 115,
          "genre_id": 10,
          "hype": null,
          "id": 2453179,
          "language_id": 5,
          "nsfw": false,
          "offset": 0,
          "play_count": 15279,
          "preview_url": "https://b.ppy.sh/preview/2453179.mp3",
          "source": "",
          "spotlight": false,
          "status": "ranked",
          "title": "First Blush",
          "title_unicode": "First Blush",
          "track_id": 4011,
          "user_id": 30730829,
          "video": false
        }
      }
    }
  ],
  "current_user_score": {
    "accuracy": 0.97,
    "attempts": 2,
    "completed": 1,
    "pp": 0,
    "room_id": 5182883,
    "total_score": 987654,
    "user_id": 2,
    "position": 3,
    "playlist_item_attempts": [
      {
        "attempts": 2,
        "id": 57686697,
        "passed": true
      }
    ]
  }
}
            """.trimIndent()
        )

        assertNull(shown.currentPlaylistItem)
        assertNull(shown.difficultyRange)
        assertEquals(1, shown.playlist?.size)
        assertEquals(3, shown.currentUserScore?.position)
        assertEquals(true, shown.currentUserScore?.playlistItemAttempts?.single()?.passed)
    }

    @Test
    fun `room leaderboard decodes`() {
        val leaderboard = json.decodeFromString<RoomLeaderboard>(
            """
{
  "leaderboard": [
    {
      "accuracy": 0.9712,
      "attempts": 1,
      "completed": 1,
      "pp": 0,
      "room_id": 5182883,
      "total_score": 987654,
      "user_id": 36151771,
      "user": {
        "avatar_url": "https://a.ppy.sh/36151771?1789506702.jpeg",
        "country_code": "FI",
        "default_group": "default",
        "id": 36151771,
        "is_active": true,
        "is_bot": false,
        "is_deleted": false,
        "is_online": true,
        "is_supporter": false,
        "last_visit": "2026-12-01T17:18:55Z",
        "pm_friends_only": true,
        "profile_colour": null,
        "profile_hue": null,
        "username": "Janette_UwU"
      }
    }
  ],
  "user_score": null
}
            """.trimIndent()
        )

        assertEquals(1, leaderboard.leaderboard.size)
        assertEquals(987654L, leaderboard.leaderboard.single().totalScore)
        assertNull(leaderboard.userScore)
    }

    @Test
    fun `date helper counts days since 1970`() {
        assertEquals(0L, IsoDate.epochDay("1970-01-01"))
        assertEquals(-1L, IsoDate.epochDay("1969-12-31"))
        assertEquals(11016L, IsoDate.epochDay("2000-02-29"))
        assertNull(IsoDate.epochDay("2026-1-1"))
        assertNull(IsoDate.epochDay("2026-13-01"))
    }
}
