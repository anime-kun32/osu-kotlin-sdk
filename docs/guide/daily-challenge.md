# Daily Challenge

Every day osu! opens a **Daily Challenge**: one beatmap that everybody plays for 24 hours. In the API it is a normal multiplayer room, and the SDK wraps it in a `DailyChallenge` so you get the useful parts directly. It only needs the `public` scope, so client credentials are enough.

```kotlin
import com.animekun32.credentials.Auth

val api = Auth(CLIENT_ID, CLIENT_SECRET).createAsync()

val challenge = api.getDailyChallenge() ?: return

println(challenge.date)             // 2026-12-01
println(challenge.endsAt)           // 2026-12-02T00:00:00Z
println(challenge.timeRemaining())  // PT6H12M..., a java.time.Duration
println("${challenge.artist} - ${challenge.title} [${challenge.difficultyName}]")
println(challenge.participantCount)
```

## What you get

| Property | What it is |
|---|---|
| `date` | The challenge's UTC date as `yyyy-MM-dd`. It is the date of `startsAt`, which is how osu! itself names a challenge. |
| `startsAt`, `endsAt` | `java.time.Instant`. A challenge opens a few minutes after midnight UTC and ends at midnight UTC. |
| `startsAtEpochMillis`, `endsAtEpochMillis` | The same as milliseconds, handy for timers. |
| `timeRemaining()` / `timeUntilStart()` | `java.time.Duration`; `Duration.ZERO` once it is over (or started). |
| `isActive()`, `hasStarted()`, `hasEnded()` | State at a moment in time. Pass your own `now` to test. |
| `beatmapId`, `beatmap`, `beatmapset` | The challenge's beatmap. |
| `title`, `artist`, `difficultyName`, `starRating` | Shortcuts into the beatmap. |
| `rulesetId`, `requiredMods`, `allowedMods`, `freestyle` | The rules of the challenge. |
| `participantCount` | How many players took part so far. |
| `leaderboard` | The leaderboard, if you asked for it (below). |
| `url` | The room's page on osu!. |
| `room` | The raw `Room`, if you need something not listed. |

!!! note "The end time comes from osu!"
    `endsAt` is the real value osu! sends for that challenge. It is not computed from "24 hours after the start".

## With the leaderboard

```kotlin
val challenge = api.getDailyChallenge(withLeaderboard = true, leaderboardLimit = 10) ?: return

challenge.leaderboard?.leaderboard?.forEachIndexed { index, row ->
    println("#${index + 1} ${row.user?.username}: ${row.totalScore}")
}
```

The rows are already in rank order, best first. `row.accuracy` is the average accuracy and `row.attempts` the number of tries. The leaderboard is a second request; `leaderboard.userScore` is your own row and stays `null` without a logged-in user.

## Another day, or a list of days

```kotlin
val yesterday = api.getDailyChallenge(date = "2026-11-30")   // null if there was none
val lastWeek = api.getDailyChallenges(limit = 7)            // newest first
```

Only about the last 500 days can be found by date.

## A countdown in Jetpack Compose

```kotlin
@Composable
fun DailyChallengeCountdown(challenge: DailyChallenge) {
    var seconds by remember { mutableStateOf(challenge.timeRemaining().seconds) }

    LaunchedEffect(challenge.id) {
        while (seconds > 0) {
            delay(1_000)
            seconds = challenge.timeRemaining().seconds
        }
    }

    Text("%02d:%02d:%02d".format(seconds / 3600, seconds % 3600 / 60, seconds % 60))
}
```

## Good to know

- **Between two challenges.** Around midnight UTC no challenge is open for a few minutes. `getDailyChallenge()` then returns the upcoming or just-ended one, so check `isActive()` (and use `timeUntilStart()`) before showing a countdown.
- **Android and `java.time`.** The time helpers use `java.time`, which needs API 26 or core library desugaring.
- **Where it comes from.** The SDK finds the challenge with `GET rooms?category=daily_challenge`, so it downloads one room, not every room. That `category` filter is not in the official osu! docs; it comes from the osu-web source and could change.
- **`rooms/{id}/events`** only works for realtime rooms, so it is not used for daily challenges.

See the [Multiplayer endpoints](../endpoints/multiplayer.md) for every method.
