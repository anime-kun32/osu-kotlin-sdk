# Teams

Team profiles, members and statistics.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`getTeam`](#get-team) | Returns a team with its leader, members and statistics. *(new in 1.2.0)* |

---

## Get Team

```kotlin
suspend fun getTeam(team: String, mode: Ruleset? = null): TeamExtended
```

Returns a team with its leader, members and statistics.

Requires the `public` scope. *(new in 1.2.0)*

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-team](https://osu.ppy.sh/docs/index.html#get-team)

| Attribute | Description |
|---|---|
| team | The team's ID, or its short name prefixed with `@` (for example `@TEAM`). |
| mode | (Optional) The ruleset to return statistics for. Defaults to the team's default ruleset. |
