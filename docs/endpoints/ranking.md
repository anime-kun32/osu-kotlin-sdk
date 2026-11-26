# Ranking

Performance, score and kudosu rankings, and spotlights.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`getKudosuRanking`](#get-kudosu-ranking) | Gets the kudosu ranking. |
| [`getRanking`](#get-ranking) | Gets the current ranking for the specified type and game mode. |
| [`getSpotlights`](#get-spotlights) | Gets the list of spotlights. |

---

## Get Kudosu Ranking

```kotlin
suspend fun getKudosuRanking(page: Int? = null): KudosuRankingResponse
```

Gets the kudosu ranking.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-kudosu-ranking](https://osu.ppy.sh/docs/index.html#get-kudosu-ranking)

| Attribute | Description                                                                                |
|-----------|--------------------------------------------------------------------------------------------|
| page      | (Optional) Ranking page.                                                                   |

## Get Ranking

```kotlin
suspend fun getRanking(rankingType: RankingType, mode: Ruleset, country: String? = null, cursor: Rankings.Cursor? = null, filter: String? = "all", spotlight: String? = null, variant: String? = null): Rankings
```

Gets the current ranking for the specified type and game mode.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-ranking](https://osu.ppy.sh/docs/index.html#get-ranking)

| Attribute | Description                                                                                |
|-----------|--------------------------------------------------------------------------------------------|
| rankingType | Ranking type.                                                                               |
| mode      | Ruleset. User default if not specified.                                                    |
| country   | (Optional) Filter ranking by country code. Only available for type of performance.         |
| cursor    | (Optional) Cursor for pagination.                                                           |
| filter    | (Optional) Either all (default) or friends.                                                 |
| spotlight | (Optional) The id of the spotlight if type is charts. Ranking for latest spotlight will be returned if not specified. |
| variant   | (Optional) Filter ranking to specified mode variant. For mode of mania, it's either 4k or 7k. Only available for type of performance. |

## Get Spotlights

```kotlin
suspend fun getSpotlights(): SpotlightsRankingResponse
```

Gets the list of spotlights.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-spotlights](https://osu.ppy.sh/docs/index.html#get-spotlights)
