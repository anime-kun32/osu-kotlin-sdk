# Scores

Download scores, list recent scores, and manage pinned scores.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`downloadScore`](#download-score) | This method returns ByteArray from Score |
| [`getScore`](#get-scores) | Returns all passed scores. |
| [`pinScore`](#pin-score) | Pins a score to the authenticated user's profile. *(new in 1.2.0)* |
| [`unpinScore`](#unpin-score) | Unpins a score from the authenticated user's profile. *(new in 1.2.0)* |
| [`reorderPinnedScore`](#reorder-pinned-score) | Changes where a pinned score sits on the authenticated user's profile. *(new in 1.2.0)* |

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

## Pin Score

```kotlin
suspend fun pinScore(scoreId: Long)
```

Pins a score to the authenticated user's profile.

Acts on the authenticated user, so it needs the [authorization code grant](../guide/authentication.md). *(new in 1.2.0)*

Implements endpoint: [https://osu.ppy.sh/docs/index.html#pin-score](https://osu.ppy.sh/docs/index.html#pin-score)

| Attribute | Description |
|---|---|
| scoreId | The ID of the score to pin. |

## Unpin Score

```kotlin
suspend fun unpinScore(scoreId: Long)
```

Unpins a score from the authenticated user's profile.

Acts on the authenticated user, so it needs the [authorization code grant](../guide/authentication.md). *(new in 1.2.0)*

Implements endpoint: [https://osu.ppy.sh/docs/index.html#unpin-score](https://osu.ppy.sh/docs/index.html#unpin-score)

| Attribute | Description |
|---|---|
| scoreId | The ID of the score to unpin. |

## Reorder Pinned Score

```kotlin
suspend fun reorderPinnedScore(scoreId: Long, afterScoreId: Long? = null, beforeScoreId: Long? = null)
```

Changes where a pinned score sits on the authenticated user's profile. Give `afterScoreId` or `beforeScoreId` (at least one is required).

Acts on the authenticated user, so it needs the [authorization code grant](../guide/authentication.md). *(new in 1.2.0)*

Implements endpoint: [https://osu.ppy.sh/docs/index.html#reorder-pinned-score](https://osu.ppy.sh/docs/index.html#reorder-pinned-score)

| Attribute | Description |
|---|---|
| scoreId | The ID of the pinned score to move. |
| afterScoreId | (Optional) Move the score after this pinned score. |
| beforeScoreId | (Optional) Move the score before this pinned score. |
