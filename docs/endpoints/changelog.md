# Changelog

osu! release builds and the changelog listing.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`getChangelogBuild`](#get-changelog-build) | Returns details of the specified build. |
| [`getChangelogListing`](#get-changelog-listing) | Returns a listing of update streams, builds, and changelog entries. |
| [`lookupChangelogBuild`](#lookup-changelog-build) | Returns details of the specified build. |

---

## Get Changelog Build

```kotlin
suspend fun getChangelogBuild(stream: String, build: String): Build
```

Returns details of the specified build.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-changelog-build](https://osu.ppy.sh/docs/index.html#get-changelog-build)

| Attribute | Description                |
|-----------|----------------------------|
| stream    | (Optional) Update stream name. |
| build     | (Optional) Build version.  |

## Get Changelog Listing

```kotlin
suspend fun getChangelogListing(from: String? = null, maxId: Int? = null, stream: String? = null, to: String? = null, messageFormats: List<String>? = listOf("html, markdown")): BuildResponse
```

Returns a listing of update streams, builds, and changelog entries.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-changelog-listing](https://osu.ppy.sh/docs/index.html#get-changelog-listing)

| Attribute      | Description                                                |
|----------------|------------------------------------------------------------|  
| from           | (Optional) Minimum build version.                           |
| maxId          | (Optional) Maximum build ID.                                |
| stream         | (Optional) Stream name to return builds from.               |
| to             | (Optional) Maximum build version.                           |
| messageFormats | (Optional) html, markdown. Default to both.                |

## Lookup Changelog Build

```kotlin
suspend fun lookupChangelogBuild(build: String, messageFormats: List<String>? = listOf("html, markdown")): Build
```

Returns details of the specified build.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#lookup-changelog-build](https://osu.ppy.sh/docs/index.html#lookup-changelog-build)

| Attribute      | Description                                                |
|----------------|------------------------------------------------------------|  
| build          | (Optional) Build version, update stream name, or build ID. |
| messageFormats | (Optional) html, markdown. Default to both.                |
