# Multiplayer

Playlist (multiplayer) rooms, their leaderboards and scores, and the daily challenge.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`getDailyChallenge`](#get-daily-challenge) | Returns the current daily challenge, or the one of a given day, or `null` if there is none. *(new in 1.2.0)* |
| [`getDailyChallenges`](#get-daily-challenges) | Returns the most recent daily challenges, newest first. *(new in 1.2.0)* |
| [`getMultiplayerRooms`](#get-multiplayer-rooms) | Returns a list of multiplayer rooms. *(category filter new in 1.2.0)* |
| [`getRoom`](#get-room) | Returns one multiplayer room, including its playlist. *(new in 1.2.0)* |
| [`getRoomLeaderboard`](#get-room-leaderboard) | Returns the leaderboard of a room, best first. *(new in 1.2.0)* |
| [`getMultiplayerScores`](#get-multiplayer-scores) | Returns a list of scores for specified playlist item. |

---

## Get Daily Challenge

```kotlin
suspend fun getDailyChallenge(date: String? = null, withLeaderboard: Boolean = false, leaderboardLimit: Int? = null): DailyChallenge?
```

Returns the current daily challenge, or the one of a given day, or `null` if there is none. See the [Daily Challenge guide](../guide/daily-challenge.md) for what you get back.

!!! note "Between two challenges"
    Around midnight UTC no challenge is open for a few minutes. You then get the upcoming (or just ended) one, so check `isActive()` before showing a countdown.

Requires the `public` scope. Not in the official osu! docs; the behavior comes from the osu-web source. *(new in 1.2.0)*

| Attribute | Description |
|---|---|
| date | (Optional) A UTC date like `2026-12-01`. The current challenge if omitted. Only about the last 500 days can be found. |
| withLeaderboard | (Optional) Also load the challenge's leaderboard (one more request). |
| leaderboardLimit | (Optional) Number of leaderboard rows, 1 to 50. |

## Get Daily Challenges

```kotlin
suspend fun getDailyChallenges(limit: Int = 30): List<DailyChallenge>
```

Returns the most recent daily challenges, newest first.

Requires the `public` scope. Not in the official osu! docs; the behavior comes from the osu-web source. *(new in 1.2.0)*

| Attribute | Description |
|---|---|
| limit | (Optional) Number of challenges, 1 to 500. |

## Get Multiplayer Rooms

```kotlin
suspend fun getMultiplayerRooms(limit: Int? = null, mode: String? = "active", seasonId: String? = null, sort: String? = null, typeGroup: String? = "playlists", category: String? = null): List<Room>
```

Returns a list of multiplayer rooms.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-multiplayer-rooms](https://osu.ppy.sh/docs/index.html#get-multiplayer-rooms)

| Attribute | Description |
|---|---|
| limit | (Optional) Maximum number of results. |
| mode | (Optional) Filter mode; active (default), all, ended, participated, owned. |
| seasonId | (Optional) Season ID to return Rooms from. |
| sort | (Optional) Sort order; ended, created. |
| typeGroup | (Optional) playlists (default) or realtime. |
| category | (Optional) normal, spotlight, featured_artist or daily_challenge. Not in the official docs; it comes from the osu-web source. *(new in 1.2.0)* |

## Get Room

```kotlin
suspend fun getRoom(roomId: Int): Room
```

Returns one multiplayer room, including its playlist.

Requires the `public` scope. Not in the official osu! docs; the behavior comes from the osu-web source. *(new in 1.2.0)*

| Attribute | Description |
|---|---|
| roomId | The id of the room. |

## Get Room Leaderboard

```kotlin
suspend fun getRoomLeaderboard(roomId: Int, limit: Int? = null, page: Int? = null): RoomLeaderboard
```

Returns the leaderboard of a room, best first. `userScore` is the authenticated user's own row, and is `null` when there is no user (for example with client credentials).

Requires the `public` scope. Not in the official osu! docs; the behavior comes from the osu-web source. *(new in 1.2.0)*

| Attribute | Description |
|---|---|
| roomId | The id of the room. |
| limit | (Optional) Number of rows, 1 to 50. |
| page | (Optional) Page of rows. |

## Get Multiplayer Scores

```kotlin
suspend fun getMultiplayerScores(roomId: Int, playlistId: Int, limit: Int? = null, sort: String? = null, cursorString: String? = null): MultiplayerScores
```

Returns a list of scores for specified playlist item.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-scores](https://osu.ppy.sh/docs/index.html#get-scores)

| Attribute    | Description                                                                                |
|--------------|--------------------------------------------------------------------------------------------|
| roomId       | Id of the room.                                                                            |
| playlistId   | Id of the playlist item                                                                    |
| limit        | (Optional) Number of scores to be returned.                                                |
| sort         | (Optional) score_asc or score_desc.                                                        |
| cursorString | (Optional) for pagination.                                                                 |
