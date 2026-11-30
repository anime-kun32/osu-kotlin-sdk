# Authentication

!!! tip "Imports"
    `Auth`, `Scopes` and the other types used below are in `com.animekun32.*`; see [Installation](installation.md#imports).

## 1. Create an OAuth application

Go to your [osu! account settings](https://osu.ppy.sh/home/account/edit#oauth) and create an OAuth application. You get a **client ID** (a number) and a **client secret**.
If you want to act as a user, also set the **Application Callback URL** (for example `http://localhost:3914`).

## 2. Pick a grant type

=== "Client credentials (default)"

    Read-only access to public data. No user involved.

    ```kotlin
    val api = Auth(YOUR_CLIENT_ID, YOUR_CLIENT_SECRET).createAsync()
    ```

=== "Authorization code"

    Acts as a specific user. Set `redirectUri` and the scopes you need; the grant type switches automatically.

    ```kotlin
    val api = Auth(YOUR_CLIENT_ID, YOUR_CLIENT_SECRET).apply {
        redirectUri = "http://localhost:3914" // must match the registered callback URL exactly
        scopes = listOf(Scopes.PUBLIC, Scopes.IDENTIFY, Scopes.FRIENDS_READ)
    }.createAsync()
    ```

    On the first request the SDK opens your browser and listens on the host and port of `redirectUri` to receive the authorization code.
    That needs a desktop environment. **On Android, or any machine without a browser, see [Android](android.md)**, which shows how to get the code yourself and pass it in with `authorizationCode`.

=== "Existing tokens"

    If you already have tokens (for example saved from an earlier login), pass them to the constructor instead of logging in again. Set `redirectUri` too when they came from a user login, so the SDK can refresh them:

    ```kotlin
    val api = Auth(
        YOUR_CLIENT_ID, YOUR_CLIENT_SECRET,
        redirectUri = "http://localhost:3914",
        accessToken = savedAccessToken,
        refreshToken = savedRefreshToken,
    ).createAsync()
    ```

    !!! note
        `accessToken` is read when `Auth` is created, so pass it as a constructor argument. Setting it later (for example inside `apply { }`) has no effect.

## Saving tokens between runs

User tokens expire after about 24 hours. The SDK refreshes them for you with the refresh token (no browser) and reports every new pair through `onTokens`, so you can save them:

```kotlin
val auth = Auth(CLIENT_ID, CLIENT_SECRET, redirectUri = "http://localhost:3914",
    accessToken = saved?.access, refreshToken = saved?.refresh)
auth.onTokens = { access, refresh -> store.save(access, refresh) }
val api = auth.createAsync()
```

!!! info "New in 1.2.0"
    Before 1.2.0 a refresh re-ran the whole browser login. Refreshing with the refresh token and `onTokens` are new.

## Scopes

Set `scopes` on `Auth`. The default is `listOf(Scopes.PUBLIC)`.

| Constant | Value | Allows |
|---|---|---|
| `PUBLIC` | `public` | Reading publicly available data on behalf of the user. |
| `IDENTIFY` | `identify` | Reading the user's own profile (`getOwnData`). |
| `FRIENDS_READ` | `friends.read` | Reading the user's friend list (`getFriends`). |
| `CHAT_READ` | `chat.read` | Reading the user's chat messages and channels. |
| `CHAT_WRITE` | `chat.write` | Sending chat messages on the user's behalf. |
| `CHAT_WRITE_MANAGE` | `chat.write_manage` | Joining and leaving chat channels on the user's behalf. |
| `FORUM_WRITE` | `forum.write` | Creating and editing forum posts on the user's behalf. |
| `FORUM_WRITE_MANAGE` | `forum.write_manage` | Managing forum topics on the user's behalf. *(new in 1.2.0)* |
| `GROUP_PERMISSIONS` | `group_permissions` | Lets `delegate` tokens inherit the owner's group permissions in some cases. *(new in 1.2.0)* |
| `MULTIPLAYER_WRITE_MANAGE` | `multiplayer.write_manage` | Creating and managing multiplayer rooms. This is a separate SignalR-based API that this SDK doesn't wrap. *(new in 1.2.0)* |
| `DELEGATE` | `delegate` | Acting as the owner of your client. Client credentials only. See below. |

If a request needs a scope you didn't ask for, you get a [`ScopeMissingException`](errors.md).

## Delegation (bots)

A client-credentials token normally has no user behind it. With the `delegate` scope it acts as the **owner of your OAuth application**, which is how chat bots work. osu! only allows this for [bot accounts](https://osu.ppy.sh/wiki/en/Bot_account).

```kotlin
val api = Auth(YOUR_CLIENT_ID, YOUR_CLIENT_SECRET).apply {
    scopes = listOf(Scopes.DELEGATE, Scopes.CHAT_READ, Scopes.CHAT_WRITE)
}.createAsync()
```

!!! note
    With delegation, every requested scope must itself support delegation, so don't mix in `PUBLIC`.
    The SDK only forwards your scope list for client-credentials requests when `DELEGATE` is in it;
    otherwise it requests `public`, as before. *(Fixed in 1.2.0: previously `public` was always sent, so delegation was impossible.)*

## API version

The SDK sends osu!'s `x-api-version` header so responses keep a stable shape. The default is `Version.V2025_04_10`; override it with `version` on `Auth`.

```kotlin
Auth(id, secret).apply { version = Version.V2024_07_30 }
```
