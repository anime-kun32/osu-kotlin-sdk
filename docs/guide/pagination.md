# Pagination

Endpoints that can return more than one page accept a cursor, and their response has a `cursorString`. Pass it back to get the next page; when it is `null` there are no more pages.

```kotlin
var cursor: String? = null

do {
    val page = api.getScore(Ruleset.OSU, cursorString = cursor)
    page.scores.forEach { println("${it.id}: ${it.totalScore}") }
    cursor = page.cursorString
} while (cursor != null)
```

!!! note "Parameter names differ"
    Most methods call the parameter `cursorString`, but a few use `cursor` (for example `getBeatmapPacks`).
    Check the method's signature on its [endpoint page](../endpoints/index.md).

Some endpoints paginate with a plain `page` number instead (for example `getBeatmapsetDiscussion`). Those say so in their attribute table.
