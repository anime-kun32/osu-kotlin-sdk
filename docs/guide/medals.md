# Medals

osu! tells you which medals a user has **earned** (an id and a date). It does **not** tell you what a medal is. The list with names, descriptions, groupings and icons is not in the API; osu! only puts it in the HTML of its website's profile page.

The SDK handles both parts. You export the list once, and the SDK matches it against what a user earned.

## Earned medals (no setup)

Every user already has them:

```kotlin
val user = api.getUser("21009314")

user.userAchievements?.forEach {
    println("medal #${it.achievementId} earned ${it.achievedAt}")
}
```

## The full medal list: export it once

1. Open any profile in a desktop browser, for example `https://osu.ppy.sh/users/2`.
2. Open the developer console (`F12`, then the Console tab).
3. Paste this and press Enter. It copies the medal list to your clipboard:

```js
copy(JSON.stringify(
  [...document.querySelectorAll('[data-initial-data]')]
    .map(e => JSON.parse(e.dataset.initialData))
    .find(d => d.achievements).achievements
))
```

4. Paste the clipboard into a file named `medals.json`.

If the browser refuses to paste into the console, type `allow pasting` first.

!!! warning "Do this by hand, not from your app"
    Reading the website from inside your app is not what the API is for, can break whenever the page changes, and is not supported by this SDK. Export the file yourself and ship or host it.

Each medal in the file looks like this:

| Field | What it is |
|---|---|
| `id` | The id used by a user's earned medals. |
| `name`, `description` | What the medal is called and how it is described (`description` can be empty). |
| `grouping` | The group the website puts it in, such as "Skill" or "Hush-Hush". |
| `ordering` | Position inside its group. |
| `slug`, `icon_url` | Short name and the URL of the medal image. |
| `mode` | The ruleset it belongs to, or `null` for all. |
| `instructions` | How to get it, for medals that say so. |
| `achieved_count`, `achieved_percent` | How many players have it, when you exported. |

## Use it

```kotlin
import com.animekun32.models.medals.MedalCatalog

// Android: put medals.json in app/src/main/assets
val text = context.assets.open("medals.json").bufferedReader().use { it.readText() }
val catalog = MedalCatalog.fromJson(text)

// all medals
catalog.medals.forEach { println("${it.name} [${it.grouping}] ${it.description}") }

// the ones a user earned, newest first
val earned = api.getUserMedals("21009314", catalog)
earned.forEach { println("${it.medal.name} earned ${it.achievedAt}") }
```

`fromJson` accepts the array you exported, or the whole object the profile page holds (the one with an `achievements` array).

More ways to use the catalog:

```kotlin
val user = api.getUser("21009314")

catalog.missingFor(user)     // medals the user does not have yet
catalog.progress(user)       // MedalProgress(earned = 120, total = 300), with .percent
catalog.groupings            // ["Skill", "Hush-Hush", ...] in the order they first appear
catalog.inGrouping("Skill")  // medals of one group
catalog.byId(1)              // one medal by id
catalog.bySlug("some-slug")  // or by slug
```

In Jetpack Compose you can show a medal with its `iconUrl`, for example with Coil's `AsyncImage(model = medal.iconUrl, contentDescription = medal.name)`.

## Keeping the list current

- osu! adds medals now and then. If `catalog.unknownFor(user)` is not empty, the user has medals your file does not know about, so export it again.
- Medals that osu! has retired may be missing from the website's list. Users who earned them show up under `unknownFor`.
- `achievedCount` and `achievedPercent` are from the day you exported.
- You can host `medals.json` on your own site and download it when the app starts, so you can update it without releasing a new app version.

See [Get User Medals](../endpoints/users.md#get-user-medals) for the method.
