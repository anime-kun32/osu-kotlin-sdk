# Beatmapsets

Search for and fetch beatmapsets and their events.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`searchBeatmapset`](#search-beatmapset) | Searches beatmapsets. *(filters new in 1.2.0)* |
| [`getBeatmapset`](#get-beatmapset) | Returns the beatmapset with the given ID. |
| [`getBeatmapsetEvents`](#get-beatmapset-events) | Returns a list of beatmapset events. |

---

## Search Beatmapset

```kotlin
suspend fun searchBeatmapset(
    cursorString: String? = null,
    query: String? = null,
    mode: Ruleset? = null,
    status: String? = null,
    genre: Int? = null,
    language: Int? = null,
    extra: List<String>? = null,
    general: List<String>? = null,
    nsfw: Boolean? = null,
    played: String? = null,
    ranks: List<String>? = null,
    sort: String? = null
): SearchBeatmapsetResponse
```

Searches beatmapsets. Every filter is optional. Returns one page of results with a `cursorString` for the next page (see [Pagination](../guide/pagination.md)).

!!! note "The filters are not in the official docs"
    The osu! API docs list this endpoint as "TODO: documentation". The filters below come from the osu-web source code, so they could change without notice. *(filters new in 1.2.0)*

Implements endpoint: [https://osu.ppy.sh/docs/index.html#search-beatmapset](https://osu.ppy.sh/docs/index.html#search-beatmapset)

| Attribute | Description |
|---|---|
| cursorString | (Optional) CursorString for pagination. |
| query | (Optional) Text to search for. Supports the osu! website search syntax. |
| mode | (Optional) Only beatmapsets that have a beatmap in this ruleset. |
| status | (Optional) One of `any`, `leaderboard`, `ranked`, `qualified`, `loved`, `favourites`, `pending`, `wip`, `graveyard`, `mine`. |
| genre | (Optional) Genre id. |
| language | (Optional) Language id. |
| extra | (Optional) Any of `video`, `storyboard`. |
| general | (Optional) Any of `recommended`, `converts`, `follows`, `spotlights`, `featured_artists`. |
| nsfw | (Optional) Whether to include explicit content. |
| played | (Optional) Supporter only. One of `any`, `played`, `unplayed`. |
| ranks | (Optional) Supporter only. Any of `XH`, `X`, `SH`, `S`, `A`, `B`, `C`, `D`. |
| sort | (Optional) Field and direction, like `ranked_desc` or `title_asc`. Fields: `artist`, `creator`, `difficulty`, `favourites`, `nominations`, `plays`, `ranked`, `rating`, `relevance`, `title`, `updated`. |

```kotlin
val page = api.searchBeatmapset(query = "camellia", mode = Ruleset.OSU, status = "ranked", sort = "plays_desc")
page.beatmapsets.forEach { println(it.id) }
```

## Get Beatmapset

```kotlin
suspend fun getBeatmapset(beatmapsetId: Int): Beatmapset
```

Returns the beatmapset with the given ID.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-beatmapset](https://osu.ppy.sh/docs/index.html#get-beatmapset)

| Attribute    | Description                |
|--------------|----------------------------|
| beatmapsetId | The ID of the beatmapset.  |

## Get Beatmapset Events

```kotlin
suspend fun getBeatmapsetEvents(): BeatmapsetEventsResponse
```

Returns a list of beatmapset events.

!!! note
    The SDK doesn't expose any filters for this endpoint yet.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-beatmapset-events](https://osu.ppy.sh/docs/index.html#get-beatmapset-events)

No parameters.
