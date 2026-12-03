# OsuKDK

A Kotlin wrapper for the [osu! API v2](https://osu.ppy.sh/docs/index.html). It handles OAuth for you, returns typed models, and works from Kotlin (coroutines) and Java (blocking).

## Quick start

```kotlin
import com.animekun32.credentials.Auth

val api = Auth(YOUR_CLIENT_ID, YOUR_CLIENT_SECRET).createAsync()

val user = api.getUser(21009314)
println(user.username)
```

That's it for public data. You only need extra setup for things that act *as a user* (chat, friends, forum posting): see [Authentication](guide/authentication.md).

## Where to next

| I want to... | Go to |
|---|---|
| Add the library to my project | [Installation](guide/installation.md) |
| Get a client ID/secret and pick scopes | [Authentication](guide/authentication.md) |
| Use it from Java, or without coroutines | [Async & sync](guide/async-and-sync.md) |
| Use it in an Android app | [Android](guide/android.md) |
| Send and receive chat messages | [Using chat](guide/chat.md) |
| Page through big result lists | [Pagination](guide/pagination.md) |
| Show the osu! Daily Challenge and its end time | [Daily Challenge](guide/daily-challenge.md) |
| Show all medals and the ones a user earned | [Medals](guide/medals.md) |
| Understand the returned objects | [Working with models](guide/models.md) |
| Handle failures and rate limits | [Errors](guide/errors.md) |
| Find a specific method | [Endpoints overview](endpoints/index.md) |
| Know why some osu! routes are missing | [Not included (lazer-only)](guide/lazer-only.md) |
| See what changed between versions | [Changelog](changelog.md) |
