# 🎧 OsuKDK ([Documentation](https://anime-kun32.github.io/osu-kotlin-sdk/))

[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.0-blueviolet?logo=kotlin)](https://kotlinlang.org)
[![API](https://img.shields.io/badge/osu!%20API-v2-orange)](https://osu.ppy.sh/docs/index.html)

A Kotlin wrapper for the osu! v2 API designed to simplify integration with the official osu! API endpoints.

> **Note:** I'm not the original author of this project. The original SDK was created by [Vinnih](https://github.com/Vinnih-1/osu-kotlin-sdk) and is no longer maintained, so I'm continuing to maintain it in this fork. Full credit for the original work goes to them.

This project needs to be used with Kotlin Coroutines, you can see more information [here](https://github.com/Kotlin/kotlinx.coroutines).

---

- [Installation](https://github.com/anime-kun32/osu-kotlin-sdk/tree/master?tab=readme-ov-file#installation)
- [Quickstart](https://github.com/anime-kun32/osu-kotlin-sdk/tree/master?tab=readme-ov-file#quickstart)
- [Using chat](https://github.com/anime-kun32/osu-kotlin-sdk/tree/master?tab=readme-ov-file#using-chat)
- [New in 1.2.0](https://github.com/anime-kun32/osu-kotlin-sdk/tree/master?tab=readme-ov-file#new-in-120)
- [Requirements](https://github.com/anime-kun32/osu-kotlin-sdk/tree/master?tab=readme-ov-file#requirements)

## Installation

You can add OsuKDK to your project using Gradle or Maven:

OsuKDK is built by [JitPack](https://jitpack.io) straight from GitHub (it is not on Maven Central).

### Gradle (Kotlin DSL)

```kotlin
// settings.gradle.kts, inside dependencyResolutionManagement { repositories { ... } }
maven("https://jitpack.io")

// app/build.gradle.kts
implementation("com.github.anime-kun32:osu-kotlin-sdk:master-SNAPSHOT")
```

### Maven

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependency>
    <groupId>com.github.anime-kun32</groupId>
    <artifactId>osu-kotlin-sdk</artifactId>
    <version>master-SNAPSHOT</version>
</dependency>
```
---

## Quickstart

```kotlin
import com.animekun32.credentials.Auth

val api = Auth(YOUR_CLIENT_ID, YOUR_CLIENT_SECRET).createAsync()
val user = api.getUser(21009314).also { println(it.username) }
```

All packages are under `com.animekun32` (`com.animekun32.enums.Ruleset`, `com.animekun32.models.users.User`, ...).

## Using chat

```kotlin
val api = Auth(YOUR_CLIENT_ID, YOUR_CLIENT_SECRET).apply {
    redirectUri = "http://localhost:3914" // This must match the registered Application Callback URL exactly.
    scopes = listOf(Scopes.PUBLIC, Scopes.CHAT_READ, Scopes.CHAT_WRITE_MANAGE, Scopes.CHAT_WRITE)
}.create()

api.sendPM(21009314, "Hello Vinnih! :D").also { (message) ->
    println(message.content)
}
```

## New in 1.2.0

Synced with the osu-web API docs up to November 2026. Only routes that work with normal OAuth tokens are included; osu!lazer-only routes are left out ([why](docs/guide/lazer-only.md)). See [CHANGELOG.md](CHANGELOG.md) for everything, including breaking changes.

| Method | Endpoint | Notes |
| --- | --- | --- |
| `lookupBeatmap(checksum, filename, id)` | [Lookup Beatmap](https://osu.ppy.sh/docs/index.html#lookup-beatmap) | Give at least one of the three |
| `getTeam(team, mode)` | [Get Team](https://osu.ppy.sh/docs/index.html#get-team) | `team` is an id or `@SHORT` name |
| `searchBeatmapset(query, mode, status, sort, ...)` | [Search Beatmapset](https://osu.ppy.sh/docs/index.html#search-beatmapset) | Filters come from the osu-web source, not the official docs |
| `lockTopic(topicId, lock)` | [Lock Topic](https://osu.ppy.sh/docs/index.html#lock-topic) | Needs `forum.write_manage` |
| `pinTopic(topicId, pin)` | [Pin Topic](https://osu.ppy.sh/docs/index.html#pin-topic) | Needs `forum.write_manage` |
| `chatKeepalive(historySince, since)` | [Chat Keepalive](https://osu.ppy.sh/docs/index.html#chat-keepalive) | Call periodically to avoid chat timeout |
| `getChatUpdates(historySince, since, includes)` | [Get Updates](https://osu.ppy.sh/docs/index.html#get-updates) | Channels + silences |
| `markChannelAsRead(channelId, messageId)` | [Mark Channel as Read](https://osu.ppy.sh/docs/index.html#mark-channel-as-read) | Marker can't move backwards |
| `getDailyChallenge(date, withLeaderboard, leaderboardLimit)` | Built on [Get Multiplayer Rooms](https://osu.ppy.sh/docs/index.html#get-multiplayer-rooms) | Today's (or a past) Daily Challenge with its date, end time, beatmap and leaderboard. See the [guide](docs/guide/daily-challenge.md) |
| `getDailyChallenges(limit)` | Built on [Get Multiplayer Rooms](https://osu.ppy.sh/docs/index.html#get-multiplayer-rooms) | The most recent Daily Challenges |
| `getRoom(roomId)`, `getRoomLeaderboard(roomId, limit, page)` | Not in the official docs | Taken from the osu-web source |
| `getUserMedals(user, catalog)` and `MedalCatalog` | Built on [Get User](https://osu.ppy.sh/docs/index.html#get-user) | A user's earned medals matched with the medal list. osu!'s API has no medal list, so you export it once; see the [guide](docs/guide/medals.md) |

```kotlin
val api = Auth(YOUR_CLIENT_ID, YOUR_CLIENT_SECRET).createAsync()

val map = api.lookupBeatmap(checksum = "0123456789abcdef0123456789abcdef")
val team = api.getTeam("@TEAM", Ruleset.OSU)
val sets = api.searchBeatmapset(query = "camellia", mode = Ruleset.OSU, status = "ranked", sort = "plays_desc")
```

Mod settings are now raw JSON with typed shortcuts:

```kotlin
val dt = score.mods.first { it.acronym == "DT" }
println(dt.speedChange)             // typed accessor
println(dt.setting("adjust_pitch")) // any other setting, as JsonElement
```

**Android:** the built-in browser login can't run there. `Auth` now has `authorizationUrl()`, `authorizationCode` and `onTokens`, plus a real refresh-token grant. See [docs/guide/android.md](docs/guide/android.md).

New scopes: `FORUM_WRITE_MANAGE`, `GROUP_PERMISSIONS`, `MULTIPLAYER_WRITE_MANAGE`. For client-credentials delegation set `scopes = listOf(Scopes.DELEGATE, ...)` on `Auth` (delegate-capable scopes only, no `PUBLIC`).

## Requirements

- [Kotlinx Coroutines](https://github.com/Kotlin/kotlinx.coroutines)

## I found a bug / I have a suggestion

You're always welcome to open an [issue](https://github.com/anime-kun32/osu-kotlin-sdk/issues). I'd really appreciate it.
