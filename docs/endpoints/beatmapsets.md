# Beatmapsets

Search for and fetch beatmapsets and their events.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`searchBeatmapset`](#search-beatmapset) | Searches beatmapsets. |
| [`getBeatmapset`](#get-beatmapset) | Returns the beatmapset with the given ID. |
| [`getBeatmapsetEvents`](#get-beatmapset-events) | Returns a list of beatmapset events. |

---

## Search Beatmapset

```kotlin
suspend fun searchBeatmapset(cursorString: String? = null): SearchBeatmapsetResponse
```

Searches beatmapsets. Returns one page of results with a `cursorString` for the next page (see [Pagination](../guide/pagination.md)).

!!! note
    The SDK only exposes pagination here. The API's search filters (query, genre, language, ...) are not available yet.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#search-beatmapset](https://osu.ppy.sh/docs/index.html#search-beatmapset)

| Attribute    | Description                |
|--------------|----------------------------|
| cursorString | CursorString for pagination. |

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
