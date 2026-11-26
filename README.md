# 🎧 OsuKDK ([Documentation](https://vinnih-1.github.io/osu-kotlin-sdk/))

[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.0-blueviolet?logo=kotlin)](https://kotlinlang.org)
[![API](https://img.shields.io/badge/osu!%20API-v2-orange)](https://osu.ppy.sh/docs/index.html)

A Kotlin wrapper for the osu! v2 API designed to simplify integration with the official osu! API endpoints.

This project needs to be used with Kotlin Coroutines, you can see more information [here](https://github.com/Kotlin/kotlinx.coroutines).

---

- [Installation](https://github.com/Vinnih-1/osu-kotlin-sdk/tree/master?tab=readme-ov-file#installation)
- [Quickstart](https://github.com/Vinnih-1/osu-kotlin-sdk/tree/master?tab=readme-ov-file#quickstart)
- [Using chat](https://github.com/Vinnih-1/osu-kotlin-sdk/tree/master?tab=readme-ov-file#using-chat)
- [New in 1.2.0](https://github.com/Vinnih-1/osu-kotlin-sdk/tree/master?tab=readme-ov-file#new-in-120)
- [Requirements](https://github.com/Vinnih-1/osu-kotlin-sdk/tree/master?tab=readme-ov-file#requirements)

## Installation

You can add OsuKDK to your project using Gradle or Maven:

### Gradle (Kotlin DSL)

```kotlin
implementation("io.github.vinnih-1:osukdk:1.1.0-beta")
```

### Maven

```xml
<dependency>
    <groupId>io.github.vinnih-1</groupId>
    <artifactId>osukdk</artifactId>
    <version>1.1.0-beta</version>
</dependency>
```
---

## Quickstart

```kotlin
val api = Auth(YOUR_CLIENT_ID, YOUR_CLIENT_SECRET).createAsync()
val user = api.getUser(21009314).also { println(it.username) }
```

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

Synced with the osu-web API docs up to November 2026. See [CHANGELOG.md](CHANGELOG.md) for the full list, including breaking changes.

| Method | Endpoint | Notes |
| --- | --- | --- |
| `lookupBeatmap(checksum, filename, id)` | [Lookup Beatmap](https://osu.ppy.sh/docs/index.html#lookup-beatmap) | Give at least one of the three |
| `getTeam(team, mode)` | [Get Team](https://osu.ppy.sh/docs/index.html#get-team) | `team` is an id or `@SHORT` name |
| `pinScore(scoreId)` | [Pin Score](https://osu.ppy.sh/docs/index.html#pin-score) | Acts on the authorized user |
| `unpinScore(scoreId)` | [Unpin Score](https://osu.ppy.sh/docs/index.html#unpin-score) | Acts on the authorized user |
| `reorderPinnedScore(scoreId, afterScoreId, beforeScoreId)` | [Reorder Pinned Score](https://osu.ppy.sh/docs/index.html#reorder-pinned-score) | One of after/before is required |
| `chatKeepalive(historySince, since)` | [Chat Keepalive](https://osu.ppy.sh/docs/index.html#chat-keepalive) | Call periodically to avoid chat timeout |
| `getChatUpdates(historySince, since, includes)` | [Get Updates](https://osu.ppy.sh/docs/index.html#get-updates) | Channels + silences |
| `markChannelAsRead(channelId, messageId)` | [Mark Channel as Read](https://osu.ppy.sh/docs/index.html#mark-channel-as-read) | Marker can't move backwards |

```kotlin
val api = Auth(YOUR_CLIENT_ID, YOUR_CLIENT_SECRET).createAsync()

val map = api.lookupBeatmap(checksum = "0123456789abcdef0123456789abcdef")
val team = api.getTeam("@TEAM", Ruleset.OSU)
println("${map.id} / ${team.name} (${team.members?.size ?: 0} members)")
```

Mod settings are now raw JSON with typed shortcuts:

```kotlin
val dt = score.mods.first { it.acronym == "DT" }
println(dt.speedChange)            // typed accessor
println(dt.setting("adjust_pitch")) // any other setting, as JsonElement
```

New scopes: `FORUM_WRITE_MANAGE`, `GROUP_PERMISSIONS`, `MULTIPLAYER_WRITE_MANAGE`. To use client-credentials delegation, set `scopes = listOf(Scopes.DELEGATE, ...)` on `Auth` (delegate-capable scopes only, no `PUBLIC`).

## Requirements

- [Kotlinx Coroutines](https://github.com/Kotlin/kotlinx.coroutines)

## I found a bug / I have a suggestion

You're always welcome to open an [issue](https://github.com/Vinnih-1/osu-kotlin-sdk/issues). I'd really appreciate it.