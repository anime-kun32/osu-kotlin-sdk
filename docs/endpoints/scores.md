# Scores

Download scores and list recent scores.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`downloadScore`](#download-score) | This method returns ByteArray from Score |
| [`getScore`](#get-scores) | Returns all passed scores. |

---

## Download Score

```kotlin
suspend fun downloadScore(scoreId: Long, isOldFormat: Boolean? = false): ByteArray
```

This method returns ByteArray from Score

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-apiv2scoresscoredownload](https://osu.ppy.sh/docs/index.html#get-apiv2scoresscoredownload)

| Attribute   | Description                                                                                                                                                                                                             |
|-------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| scoreId     | Id of the Score                                                                                                                                                                                                         |
| isOldFormat | If your score ID is in the old format (https://osu.ppy.sh/scores/osu/4459998279) this param should be true, or if is in new format (https://osu.ppy.sh/scores/1695006824) you can ignore this param. Defaults to false. |

## Get Scores

```kotlin
suspend fun getScore(mode: Ruleset? = Ruleset.OSU, cursorString: String? = null): ScoreResponse
```

Returns all passed scores. Up to 1000 scores will be returned in order of oldest to latest. Most recent scores will be returned if cursor_string parameter is not specified.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-scores97](https://osu.ppy.sh/docs/index.html#get-scores97)

| Attribute    | Description                                |
|--------------|--------------------------------------------|
| mode         | (Optional) The Ruleset to get scores for.  |
| cursorString | (Optional) Next set of scores              |
