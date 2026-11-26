# News

The news listing and individual news posts.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`getNewsListing`](#get-news-listing) | Returns a list of news posts and related metadata. |
| [`getNewsPost`](#get-news-post) | Returns details of the specified news post. |

---

## Get News Listing

```kotlin
suspend fun getNewsListing(limit: Int? = 12, year: Int? = null, cursorString: String? = null): NewsListingResponse
```

Returns a list of news posts and related metadata.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-news-listing](https://osu.ppy.sh/docs/index.html#get-news-listing)

| Attribute    | Description                                                                                |
|--------------|--------------------------------------------------------------------------------------------|
| limit        | (Optional) Maximum number of posts (12 default, 1 minimum, 21 maximum).                   |
| year         | Year to return posts from.                                                                 |
| cursorString | for pagination.                                                                            |

## Get News Post

```kotlin
suspend fun getNewsPost(slug: String, key: String? = null): NewsPost
```

Returns details of the specified news post.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-news-post](https://osu.ppy.sh/docs/index.html#get-news-post)

| Attribute | Description                                                                                |
|-----------|--------------------------------------------------------------------------------------------|
| slug      | News post slug or ID.                                                                      |
| key       | Unset to query by slug, or id to query by ID.                                              |
