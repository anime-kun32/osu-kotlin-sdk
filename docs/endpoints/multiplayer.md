# Multiplayer

Playlist (multiplayer) rooms and their scores.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`getMultiplayerRooms`](#get-multiplayer-rooms) | Returns a list of multiplayer rooms. |
| [`getMultiplayerScores`](#get-multiplayer-scores) | Returns a list of scores for specified playlist item. |

---

## Get Multiplayer Rooms

```kotlin
suspend fun getMultiplayerRooms(limit: Int? = null, mode: String? = "active", seasonId: String? = null, sort: String? = null, typeGroup: String? = "playlists"): List<Room>
```

Returns a list of multiplayer rooms.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-match](https://osu.ppy.sh/docs/index.html#get-match)

| Attribute | Description                                                                                |
|-----------|--------------------------------------------------------------------------------------------|
| limit     | (Optional) Maximum number of results.                                                      |
| mode      | (Optional) Filter mode; active (default), all, ended, participated, owned.                |
| seasonId  | (Optional) Season ID to return Rooms from.                                                 |
| sort      | (Optional) Sort order; ended, created.                                                     |
| typeGroup | (Optional) playlists (default) or realtime.                                                |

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
