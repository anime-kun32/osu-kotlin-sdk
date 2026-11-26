# Using chat

Chat acts as a user, so it needs the [authorization code grant](authentication.md) (or [delegation](authentication.md#delegation-bots) for bots) and chat scopes.

| You want to | Scope |
|---|---|
| Read channels and messages | `CHAT_READ` |
| Send messages / PMs | `CHAT_WRITE` |
| Join and leave channels | `CHAT_WRITE_MANAGE` |

## Send a private message

> If you specify the `redirectUri` you get an authorization code grant automatically.

```kotlin
val api = Auth(YOUR_CLIENT_ID, YOUR_CLIENT_SECRET).apply {
    redirectUri = "http://localhost:3914" // must match the registered callback URL exactly
    scopes = listOf(Scopes.PUBLIC, Scopes.CHAT_READ, Scopes.CHAT_WRITE_MANAGE, Scopes.CHAT_WRITE)
}.createAsync()

api.sendPM(21009314, "Hello Vinnih! :D").also { (message) ->
    println(message.content)
}
```

## Staying connected

osu! drops idle chat sessions, so long-running bots should ping [`chatKeepalive`](../endpoints/chat.md#chat-keepalive) periodically. It also returns recent silences.
[`getChatUpdates`](../endpoints/chat.md#get-updates) returns your current channels plus silences, and [`markChannelAsRead`](../endpoints/chat.md#mark-channel-as-read) moves your read marker.

```kotlin
// run this in a coroutine, at an interval suited to your bot
val silences = api.chatKeepalive().silences

val channels = api.getChatUpdates(includes = listOf("presence")).presence.orEmpty()
channels.forEach { println("${it.name}: last message ${it.lastMessageId}") }
```

## All chat methods

See the [Chat endpoints](../endpoints/chat.md) page.
