# Users

Profiles, user scores, beatmaps, kudosu, activity and medals, plus your own data and friends.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`getUser`](#get-user) | This endpoint returns the detail of specified user. |
| [`getUsers`](#get-users) | Returns list of users. |
| [`getUserKudosu`](#get-user-kudosu) | Returns kudosu history |
| [`getUserScore`](#get-user-scores) | This method returns the scores of specified user. |
| [`getUserBeatmaps`](#get-user-beatmaps) | Returns the beatmaps of specified user. |
| [`getUserRecentActivity`](#get-user-recent-activity) | Returns recent activity. |
| [`searchBeatmapsPassed`](#search-beatmaps-passed) | Searches for the Beatmaps a User has passed by Beatmapset. |
| [`getOwnData`](#get-own-data) | Similar to Get User but with authenticated user (token owner) as user id. |
| [`getFriends`](#get-friends) | Returns a list of all your friends. |
| [`getUserMedals`](#get-user-medals) | Returns the medals a user has earned, newest first, matched against a medal list you provide. *(new in 1.2.0)* |

---

## Get User

```kotlin
suspend fun getUser(userId: Int, mode: Ruleset = Ruleset.OSU): User
```

This endpoint returns the detail of specified user.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-user](https://osu.ppy.sh/docs/index.html#get-user)

| Attribute | Description                                                |
|----------------|------------------------------------------------------------|  
| userId    | Id of the user.                                             |
| mode      | (Optional) osu mode will be used if not specified.          |

## Get Users

```kotlin
suspend fun getUsers(ids: List<String>, includeVariantStatistics: Boolean? = true): UsersResponse
```

Returns list of users.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-users](https://osu.ppy.sh/docs/index.html#get-users)

| Attribute                | Description                                                                                                |
|--------------------------|------------------------------------------------------------------------------------------------------------|
| ids                      | User id to be returned. Specify once for each user id requested. Up to 50 users can be requested at once.   |
| includeVariantStatistics | (Optional) Whether to additionally include statistics variants (default: true).                            |

## Get User Kudosu

```kotlin
suspend fun getUserKudosu(userId: Int, limit: Int? = 50, offset: String? = "0"): List<KudosuHistory>
```

Returns kudosu history

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-user-kudosu](https://osu.ppy.sh/docs/index.html#get-user-kudosu)

| Attribute | Description                                                |
|----------------|------------------------------------------------------------|  
| userId    | Id of the user.                                             |
| limit     | (Optional) Maximum number of results. defaults to 50        |
| offset    | (Optional) Result offset for pagination. defaults to 0      |

## Get User Scores

```kotlin
suspend fun getUserScore(userId: Int, type: ScoreType? = ScoreType.RECENT, legacyOnly: Boolean? = false, includeFails: Boolean? = false, mode: Ruleset? = Ruleset.OSU, offset: Int? = 0, limit: Int? = 100): List<Score>
```

This method returns the scores of specified user.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-user-scores](https://osu.ppy.sh/docs/index.html#get-user-scores)

| Attribute    | Description                                                                                                |
|--------------|------------------------------------------------------------------------------------------------------------|
| userId       | Id of the user.                                                                                             |
| type         | (Optional) Score type.                                                                                      |
| legacyOnly   | (Optional) Whether or not to exclude lazer scores. Defaults to false                                        |
| includeFails | (Optional) Only for recent scores, include scores of failed plays. Set to true to include them. Defaults to false. |
| mode         | (Optional) Mode of the scores to be returned. Defaults to osu mode.                                          |
| offset       | (Optional) Result offset for pagination. default is 0                                                        |
| limit        | (Optional) Maximum number of results. default is 100                                                         |

## Get User Beatmaps

```kotlin
suspend fun getUserBeatmaps(userId: Int, type: BeatmapPlaycountType, offset: Int? = 0, limit: Int? = 100): List<BeatmapPlayCount>
```

Returns the beatmaps of specified user.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-user-beatmaps](https://osu.ppy.sh/docs/index.html#get-user-beatmaps)

| Attribute | Description                                                |
|----------------|------------------------------------------------------------|  
| userId    | Id of the user.                                             |
| type      | Beatmap type.                                               |
| offset    | (Optional) Result offset for pagination. default is 0       |
| limit     | (Optional) Maximum number of results. default is 100        |

## Get User Recent Activity

```kotlin
suspend fun getUserRecentActivity(userId: Int, offset: Int? = 0, limit: Int? = 100): List<Event>
```

Returns recent activity.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-user-recent-activity](https://osu.ppy.sh/docs/index.html#get-user-recent-activity)

| Attribute | Description                                                |
|----------------|------------------------------------------------------------|  
| userId    | Id of the user.                                             |
| offset    | (Optional) Result offset for pagination. default is 0       |
| limit     | (Optional) Maximum number of results. default is 100        |

## Search Beatmaps Passed

```kotlin
suspend fun searchBeatmapsPassed(userId: Int, beatmapsetIds: List<Int>? = listOf(), excludeConverts: Boolean? = false, isLegacy: Boolean? = true, noDiffReduction: Boolean? = true, rulesetId: Int? = null): SearchBeatmapsPassedResponse
```

Searches for the Beatmaps a User has passed by Beatmapset.

Implements endpoint: https://osu.ppy.sh/docs/index.html#search-beatmaps-passed

| Attribute        | Description                                                                                                |
|------------------|------------------------------------------------------------------------------------------------------------|
| userId           | Id of the user.                                                                                             |
| beatmapsetIds    | (Optional) The list of Beatmapset.                                                                          |
| excludeConverts  | (Optional) Whether or not to exclude converts.                                                              |
| isLegacy         | (Optional) Whether or not to consider legacy scores. Leave empty for all scores.                            |
| noDiffReduction  | (Optional) Whether or not to exclude diff reduction mods. Defaults to true.                                 |
| rulesetId        | (Optional) The Ruleset ID. Leave empty for all rulesets.                                                    |

## Get Own Data

```kotlin
suspend fun getOwnData(mode: Ruleset? = Ruleset.OSU): User
```

Similar to Get User but with authenticated user (token owner) as user id.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-own-data](https://osu.ppy.sh/docs/index.html#get-own-data)

| Attribute | Description                                                |
|-----------|------------------------------------------------------------|
| mode      | (Optional) osu mode will be used if not specified.         |

## Get Friends

```kotlin
suspend fun getFriends(): List<UserRelation>
```

Returns a list of all your friends.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-apiv2friends](https://osu.ppy.sh/docs/index.html#get-apiv2friends)

**Note:** If your API version is less than 20241022, the attributes `relationType` and `mutual` will always be null.

**Requires:** FRIENDS_READ scope

No parameters.

## Get User Medals

```kotlin
suspend fun getUserMedals(user: String, catalog: MedalCatalog, mode: Ruleset = Ruleset.OSU): List<UserMedal>
```

Returns the medals a user has earned, newest first, matched against a medal list you provide. Each `UserMedal` has the `medal` and `achievedAt`. See the [Medals guide](../guide/medals.md) for how to get the list, because osu!'s API has none.

Built on [Get User](#get-user): the earned medals come with the user. Medals missing from your list are skipped; use `MedalCatalog.unknownFor(user)` to notice an outdated list. *(new in 1.2.0)*

| Attribute | Description |
|---|---|
| user | Id or @-prefixed username of the user. |
| catalog | The list of all medals. See `MedalCatalog.fromJson`. |
| mode | (Optional) osu mode will be used if not specified. |
