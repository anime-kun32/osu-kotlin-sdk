# Events

The site-wide events feed.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`getEvents`](#get-events) | Returns a collection of Events in order of creation time. |

---

## Get Events

```kotlin
suspend fun getEvents(sort: String? = "id_desc", cursorString: String? = null): EventsResponse
```

Returns a collection of Events in order of creation time.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-events](https://osu.ppy.sh/docs/index.html#get-events)

| Attribute    | Description                                                                |
|--------------|----------------------------------------------------------------------------|
| sort         | (Optional) Sorting option. Valid values are id_desc (default) and id_asc. |
| cursorString | (Optional) CursorString for pagination.                                   |
