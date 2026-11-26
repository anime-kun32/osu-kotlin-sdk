# Wiki

Wiki pages.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`getWikiPage`](#get-wiki-page) | The wiki article or image data. |

---

## Get Wiki Page

```kotlin
suspend fun getWikiPage(locale: String, path: String): WikiPage
```

The wiki article or image data.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-wiki-page](https://osu.ppy.sh/docs/index.html#get-wiki-page)

| Attribute | Description                                                                                |
|-----------|--------------------------------------------------------------------------------------------|
| locale    | Two-letter language code of the wiki page.                                                 |
| path      | The path name of the wiki page.                                                            |
