# Beatmaps

Look up beatmaps, their difficulty attributes and their scores.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`getUserBeatmapScore`](#get-a-user-beatmap-score) | Return a User's score on a Beatmap |
| [`getUserBeatmapScores`](#get-a-user-beatmap-scores) | Return a User's scores on a Beatmap |
| [`getBeatmapScores`](#get-beatmap-scores) | Returns the top scores for a beatmap. |
| [`getBeatmaps`](#get-beatmaps) | Returns a list of beatmaps. |
| [`getBeatmap`](#get-beatmap) | Gets beatmap data for the specified beatmap ID. |
| [`getBeatmapAttributes`](#get-beatmap-attributes) | Returns difficulty attributes of beatmap with specific mode and mods combination. |
| [`lookupBeatmap`](#lookup-beatmap) | Looks up a beatmap by checksum, filename or id. *(new in 1.2.0)* |

---

## Get a User Beatmap score

```kotlin
suspend fun getUserBeatmapScore(beatmapId: Int, userId: Int, legacyOnly: Boolean? = false, mode: Ruleset? = Ruleset.OSU, mods: String? = ""): BeatmapUserScore
```

Return a User's score on a Beatmap

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-a-user-beatmap-score](https://osu.ppy.sh/docs/index.html#get-a-user-beatmap-score)

| Attribute  | Description                                                                |
|------------|----------------------------------------------------------------------------|
| beatmapId  | Id of the Beatmap.                                                         |
| userId     | Id of the User.                                                            |
| legacyOnly | (Optional) Whether or not to exclude lazer scores. Defaults to false.      |
| mode       | (Optional) The Ruleset to get scores for.                                  |
| mods       | (Optional) An array of matching Mods, or none.                             |

## Get a User Beatmap scores

```kotlin
suspend fun getUserBeatmapScores(beatmapId: Int, userId: Int, legacyOnly: Boolean? = false, mode: Ruleset? = Ruleset.OSU): UserBeatmapsScoresResponse
```

Return a User's scores on a Beatmap

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-a-user-beatmap-scores](https://osu.ppy.sh/docs/index.html#get-a-user-beatmap-scores)

| Attribute  | Description                                                           |
|------------|-----------------------------------------------------------------------|
| beatmapId  | Id of the Beatmap.                                                    |
| userId     | Id of the User.                                                       |
| legacyOnly | (Optional) Whether or not to exclude lazer scores. Defaults to false. |
| mode       | (Optional) The Ruleset to get scores for.                             |

## Get Beatmap scores

```kotlin
suspend fun getBeatmapScores(beatmapId: Int, legacyOnly: Boolean? = false, mode: Ruleset? = Ruleset.OSU, mods: String? = "", type: String? = ""): BeatmapScores
```

Returns the top scores for a beatmap. Depending on user preferences, this may only show legacy scores.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-beatmap-scores](https://osu.ppy.sh/docs/index.html#get-beatmap-scores)

| Attribute  | Description                                                           |
|------------|-----------------------------------------------------------------------|
| beatmapId  | Id of the Beatmap.                                                    |
| legacyOnly | (Optional) Whether or not to exclude lazer scores. Defaults to false. |
| mode       | (Optional) The Ruleset to get scores for.                             |
| mods       | (Optional) An array of matching Mods, or none.                        |
| type       | (Optional) Beatmap score ranking type.                                |

## Get Beatmaps

```kotlin
suspend fun getBeatmaps(ids: List<Int>? = listOf()): BeatmapsResponse
```

Returns a list of beatmaps.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-beatmaps](https://osu.ppy.sh/docs/index.html#get-beatmaps)

| Attribute | Description                                                                                                |
|-----------|------------------------------------------------------------------------------------------------------------|  
| ids       | Beatmap IDs to be returned. Specify once for each beatmap ID requested. Up to 50 beatmaps can be requested at once. |

## Get Beatmap

```kotlin
suspend fun getBeatmap(beatmapId: Int): Beatmap
```

Gets beatmap data for the specified beatmap ID.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-beatmap](https://osu.ppy.sh/docs/index.html#get-beatmap)

| Attribute | Description                |
|-----------|----------------------------|
| beatmapId | The ID of the beatmap.     |

## Get Beatmap Attributes

```kotlin
suspend fun getBeatmapAttributes(beatmapId: Int, mods: List<ModLegacy>, mode: Ruleset): BeatmapDifficultyAttributesResponse
```

Returns difficulty attributes of beatmap with specific mode and mods combination.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-beatmap-attributes](https://osu.ppy.sh/docs/index.html#get-beatmap-attributes)

| Attribute | Description                                                                                                                                                                                                |
|-----------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| beatmapId | The ID of the beatmap.                                                                                                                                                                                     |
| mods      | array of mods                                                                                                                                                                                              |
| mode      | Ruleset of the difficulty attributes. Only valid if it's the beatmap ruleset or the beatmap can be converted to the specified ruleset. Defaults to ruleset of the specified beatmap.                        |

## Lookup Beatmap

```kotlin
suspend fun lookupBeatmap(checksum: String? = null, filename: String? = null, id: Int? = null): Beatmap
```

Looks up a beatmap by checksum, filename or id. Give at least one of them.

Requires the `public` scope. *(new in 1.2.0)*

Implements endpoint: [https://osu.ppy.sh/docs/index.html#lookup-beatmap](https://osu.ppy.sh/docs/index.html#lookup-beatmap)

| Attribute | Description |
|---|---|
| checksum | (Optional) A beatmap checksum (MD5). |
| filename | (Optional) A filename to look up. |
| id | (Optional) A beatmap ID to look up. |
