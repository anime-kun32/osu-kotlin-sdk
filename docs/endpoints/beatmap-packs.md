# Beatmap Packs

Browse beatmap packs and the beatmaps inside them.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`getBeatmapPacks`](#get-beatmap-packs) | Returns a list of beatmap packs. |
| [`getBeatmapPack`](#get-beatmap-pack) | Gets the beatmap pack for the specified beatmap pack tag. |

---

## Get Beatmap Packs

```kotlin
suspend fun getBeatmapPacks(type: BeatmapPackType? = BeatmapPackType.STANDARD, cursor: String? = ""): BeatmapPackResponse
```

Returns a list of beatmap packs.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-beatmap-packs](https://osu.ppy.sh/docs/index.html#get-beatmap-packs)

| Attribute | Description                                                      |
|-----------|------------------------------------------------------------------|
| type      | (Optional) of the beatmap packs to be returned. Defaults to standard. |
| cursor    | (Optional) for pagination.                                       |

## Get Beatmap Pack

```kotlin
suspend fun getBeatmapPack(pack: String, legacyOnly: Boolean? = false): BeatmapPack
```

Gets the beatmap pack for the specified beatmap pack tag.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-beatmap-pack](https://osu.ppy.sh/docs/index.html#get-beatmap-pack)

| Attribute  | Description                                                                                     |
|------------|-------------------------------------------------------------------------------------------------|
| pack       | The tag of the beatmap pack to be returned.                                                     |
| legacyOnly | (Optional) Whether or not to consider lazer scores for user completion data. Defaults to false. |
