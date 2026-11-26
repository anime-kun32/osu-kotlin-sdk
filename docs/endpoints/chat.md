# Chat

Send and receive messages and manage channels. Needs chat scopes; see [Using chat](../guide/chat.md).

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`sendPM`](#create-new-pm) | This endpoint allows you to create a new PM channel. |
| [`getChannelList`](#get-channel-list) | This endpoint returns a list of all joinable public channels. |
| [`getChannel`](#get-channel) | Gets details of a chat channel. |
| [`getChannelMessages`](#get-channel-messages) | This endpoint returns the chat messages for a specific channel. |
| [`sendMessageChannel`](#send-message-to-channel) | This endpoint allows you to send a message to a specific channel. |
| [`joinChannel`](#join-channel) | This endpoint allows you to join a public or multiplayer channel. |
| [`leaveChannel`](#leave-channel) | This endpoint allows you to leave a public channel. |
| [`chatKeepalive`](#chat-keepalive) | Resets the chat activity timeout, so call it periodically on long-running bots. *(new in 1.2.0)* |
| [`getChatUpdates`](#get-updates) | Returns the channels the user is in (`presence`) and recent silences (`silences`). *(new in 1.2.0)* |
| [`markChannelAsRead`](#mark-channel-as-read) | Marks a channel as read up to a message. *(new in 1.2.0)* |

---

## Create New PM

```kotlin
suspend fun sendPM(targetId: Int, message: String, isAction: Boolean = false, uuid: String? = null): CreateNewPMResponse
```

This endpoint allows you to create a new PM channel.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#create-new-pm](https://osu.ppy.sh/docs/index.html#create-new-pm)

| Attribute | Description                                                                                                |
|-----------|------------------------------------------------------------------------------------------------------------|
| targetId  | user_id of user to start PM with.                                                                          |
| message   | message to send.                                                                                           |
| isAction  | (Optional) whether the message is an action. Defaults to false.                                            |
| uuid      | (Optional) client-side message identifier which will be sent back in response and websocket json.         |

## Get Channel List

```kotlin
suspend fun getChannelList(): List<ChatChannel>
```

This endpoint returns a list of all joinable public channels.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-channel-list](https://osu.ppy.sh/docs/index.html#get-channel-list)

No parameters.

## Get Channel

```kotlin
suspend fun getChannel(channelId: Int): GetChannelResponse
```

Gets details of a chat channel.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-channel](https://osu.ppy.sh/docs/index.html#get-channel)

| Attribute | Description                |
|-----------|----------------------------|
| channelId | ID of the channel.          |

## Get Channel Messages

```kotlin
suspend fun getChannelMessages(channelId: Int, limit: Int? = 50, since: Int? = null, until: Int? = null): List<ChatMessage>
```

This endpoint returns the chat messages for a specific channel.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-channel-messages](https://osu.ppy.sh/docs/index.html#get-channel-messages)

| Attribute | Description                                                                                                |
|-----------|------------------------------------------------------------------------------------------------------------|
| channelId | The ID of the channel to retrieve messages for.                                                            |
| limit     | (Optional) number of messages to return (max of 50). Defaults to 50.                                       |
| since     | (Optional) messages after the specified message id will be returned.                                       |
| until     | (Optional) messages up to but not including the specified message id will be returned.                     |

## Send Message to Channel

```kotlin
suspend fun sendMessageChannel(channelId: Int, message: String, isAction: Boolean = false): ChatMessage
```

This endpoint allows you to send a message to a specific channel.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#send-message-to-channel](https://osu.ppy.sh/docs/index.html#send-message-to-channel)

| Attribute | Description                                                                                                |
|-----------|------------------------------------------------------------------------------------------------------------|
| channelId | The channel_id of the channel to send message to.                                                          |
| message   | message to send.                                                                                           |
| isAction  | (Optional) whether the message is an action. Defaults to false.                                            |

## Join Channel

```kotlin
suspend fun joinChannel(channelId: Int, userId: Int): ChatChannel
```

This endpoint allows you to join a public or multiplayer channel.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#join-channel](https://osu.ppy.sh/docs/index.html#join-channel)

| Attribute | Description                |
|-----------|----------------------------|
| channelId | The channel_id of the channel. |
| userId    | The user_id user.           |

## Leave Channel

```kotlin
suspend fun leaveChannel(channelId: Int, userId: Int)
```

This endpoint allows you to leave a public channel.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#leave-channel](https://osu.ppy.sh/docs/index.html#leave-channel)

| Attribute | Description                |
|-----------|----------------------------|
| channelId | The channel_id of the channel. |
| userId    | The user_id user.           |

## Chat Keepalive

```kotlin
suspend fun chatKeepalive(historySince: Int? = null, since: Long? = null): ChatKeepaliveResponse
```

Resets the chat activity timeout, so call it periodically on long-running bots. Also returns recent silences (`silences`).

Requires the `chat.read` scope. *(new in 1.2.0)*

Implements endpoint: [https://osu.ppy.sh/docs/index.html#chat-keepalive](https://osu.ppy.sh/docs/index.html#chat-keepalive)

| Attribute | Description |
|---|---|
| historySince | (Optional) Silences after this ID. Takes precedence over `since`. |
| since | (Optional) Silences after this message ID. |

## Get Updates

```kotlin
suspend fun getChatUpdates(historySince: Int? = null, since: Long? = null, includes: List<String>? = null): ChatUpdatesResponse
```

Returns the channels the user is in (`presence`) and recent silences (`silences`).

*(new in 1.2.0)*

Implements endpoint: [https://osu.ppy.sh/docs/index.html#get-updates](https://osu.ppy.sh/docs/index.html#get-updates)

| Attribute | Description |
|---|---|
| historySince | (Optional) Silences after this ID. Takes precedence over `since`. |
| since | (Optional) Silences after this message ID. |
| includes | (Optional) Which parts to return: `presence`, `silences`. Everything if omitted. |

## Mark Channel as Read

```kotlin
suspend fun markChannelAsRead(channelId: Int, messageId: Long)
```

Marks a channel as read up to a message. The read marker can't move backwards.

Requires the `chat.read` scope. *(new in 1.2.0)*

Implements endpoint: [https://osu.ppy.sh/docs/index.html#mark-channel-as-read](https://osu.ppy.sh/docs/index.html#mark-channel-as-read)

| Attribute | Description |
|---|---|
| channelId | The ID of the channel. |
| messageId | The ID of the message to mark as read up to. |
