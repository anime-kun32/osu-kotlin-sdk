# Matches

Legacy multiplayer match history.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`getMatchesListing`](#get-matches-listing) | Returns a list of matches. |
| [`getMatch`](#get-match) | Returns details of the specified match. |

---

## Get Matches Listing

```kotlin
suspend fun getMatchesListing(limit: Int? = 50, sort: String? = "id_desc", cursorString: String? = null): MatchesResponse
```

Returns a list of matches.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-matches-listing](https://osu.ppy.sh/docs/index.html#get-matches-listing)

| Attribute    | Description                                                                                |
|--------------|--------------------------------------------------------------------------------------------|
| limit        | (Optional) Maximum number of matches (50 default, 1 minimum, 50 maximum).                 |
| sort         | (Optional) id_desc for newest first; id_asc for oldest first. Defaults to id_desc.        |
| cursorString | for pagination.                                                                            |

## Get Match

```kotlin
suspend fun getMatch(matchId: Long, before: Int? = null, after: Int? = null, limit: Int? = 100): MatchResponse
```

Returns details of the specified match.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-match](https://osu.ppy.sh/docs/index.html#get-match)

| Attribute | Description                                                                                |
|-----------|--------------------------------------------------------------------------------------------|
| matchId   | Match ID.                                                                                  |
| before    | (Optional) Filter for match events before the specified MatchEvent.id.                    |
| after     | (Optional) Filter for match events after the specified MatchEvent.id.                     |
| limit     | (Optional) Maximum number of match events (100 default, 1 minimum, 101 maximum).          |
