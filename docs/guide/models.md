# Working with models

Every method returns a typed Kotlin object (`User`, `Score`, `Beatmapset`, ...). A few conventions are worth knowing.

## Optional fields are nullable

osu! only includes some fields on request, or on some endpoints. In the SDK those are nullable with a `null` default, so a missing field never crashes decoding.

```kotlin
val user = api.getUser(21009314)
println(user.country?.name)        // null if the response didn't include it
println(user.previousUsernames)    // null or a list
```

Unknown fields that osu! adds in the future are ignored, so new API fields won't break old SDK versions.

## Users: compact vs. extended

`UserCompact` holds the common fields plus all the optional ones. `User` extends it with the profile-only fields. Anything that returns "a user" gives you one of the two.

## Scores and mods

`Score.mods` is a list of `Mod`. A mod's `settings` are a raw JSON object, because each mod has different settings. The common ones have typed shortcuts:

```kotlin
val dt = score.mods.first { it.acronym == "DT" }

dt.speedChange              // Float?   typed shortcut
dt.adjustPitch              // Boolean? typed shortcut
dt.setting("some_other")    // JsonElement? anything else, by its osu! name
```

!!! info "Changed in 1.2.0"
    `Mod.settings` used to be a fixed class that silently dropped any setting it didn't list. It is now a `JsonObject`. Code that read `mod.settings?.speedChange` should use `mod.speedChange`.

Two more 1.2.0 changes on `Score`: `classicTotalScore` is a `Long` (classic scores can exceed `Int`), and `match` is a raw JSON element.

## IDs and numbers

Message IDs and score IDs are `Long`. Most other IDs are `Int`. If the compiler complains about `Int` vs `Long`, that's why.

## Timestamps

Timestamps are ISO 8601 strings exactly as osu! sends them (for example `2026-01-01T00:00:00Z`). Parse them with `java.time.Instant.parse(...)`.

## Rulesets and enums

Game modes are the `Ruleset` enum (`OSU`, `TAIKO`, `FRUITS`, `MANIA`). Other enums such as `Scopes`, `ChannelType` and `RankingType` live in the `enums` package.
