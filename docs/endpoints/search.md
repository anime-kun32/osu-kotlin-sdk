# Search

Site-wide search for users and wiki pages.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`search`](#search) | Searches users and wiki pages. |

---

## Search

```kotlin
suspend fun search(mode: String? = "all", query: String? = null, page: Int? = null): Search
```

Searches users and wiki pages.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#search](https://osu.ppy.sh/docs/index.html#search)

| Attribute | Description                                                |
|-----------|------------------------------------------------------------|  
| mode      | (Optional) Either all, user, or wiki_page. Default is all. |
| query     | (Optional) Search keyword.                                 |
| page      | Search result page. Ignored for mode all.                  |
