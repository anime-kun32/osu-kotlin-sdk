# Android

The SDK is a plain JVM library (Ktor CIO under the hood), so it works in an Android app, for example one built with Jetpack Compose. Three things are different from desktop.

| | Desktop | Android |
|---|---|---|
| Login | built-in (opens a browser, listens on a local port) | build the URL yourself, open it in a Custom Tab, hand the code to the SDK |
| Client | `createAsync()` or `createSync()` | `createAsync()` only, from a coroutine |
| Tokens | kept in memory | save them yourself with `onTokens` |

!!! warning "Don't use the built-in login on Android"
    It relies on `java.awt.Desktop`, which Android doesn't have. Use `authorizationUrl()` and `authorizationCode` as shown below. Also avoid `createSync()`: it blocks threads and uses reflection.

## Setup

Add the internet permission to `AndroidManifest.xml`, and the Custom Tabs library to Gradle:

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

```kotlin
implementation("androidx.browser:browser:<latest version>")
```

In your [osu! OAuth application](https://osu.ppy.sh/home/account/edit#oauth), set the callback URL to one your app can receive, for example `yourapp://oauth`. If the form refuses a custom scheme, use an https App Link instead.

Let your activity receive that redirect:

```xml
<activity android:name=".MainActivity" android:launchMode="singleTop" android:exported="true">
    <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="yourapp" android:host="oauth" />
    </intent-filter>
</activity>
```

## 1. Send the user to osu!

```kotlin
import com.animekun32.credentials.Auth
import com.animekun32.enums.Scopes

val auth = Auth(CLIENT_ID, CLIENT_SECRET, redirectUri = "yourapp://oauth").apply {
    scopes = listOf(Scopes.PUBLIC, Scopes.IDENTIFY, Scopes.FRIENDS_READ)
}

val state = UUID.randomUUID().toString() // keep it (ViewModel / saved state) to check later
val url = auth.authorizationUrl(state)

CustomTabsIntent.Builder().build().launchUrl(context, Uri.parse(url))
```

## 2. Receive the code

In your activity's `onCreate` and `onNewIntent`:

```kotlin
val data = intent?.data ?: return
val code = data.getQueryParameter("code") ?: return
if (data.getQueryParameter("state") != savedState) return // not our request, ignore it
```

## 3. Create the client

```kotlin
auth.authorizationCode = code
auth.onTokens = { access, refresh -> tokenStore.save(access, refresh) } // DataStore / encrypted prefs

viewModelScope.launch {
    val api = auth.createAsync()
    val me = api.getOwnData()
}
```

The code is exchanged on the first request. After that the SDK clears it and keeps the tokens.

## Next launches

Pass the saved tokens **to the constructor**. `accessToken` is read when `Auth` is created, so setting it afterwards has no effect.

```kotlin
val api = Auth(
    CLIENT_ID, CLIENT_SECRET,
    redirectUri = "yourapp://oauth",
    accessToken = saved.access,
    refreshToken = saved.refresh,
).apply {
    onTokens = { access, refresh -> tokenStore.save(access, refresh) }
}.createAsync()
```

When the access token expires (about every 24 hours), the SDK refreshes it with the refresh token, no browser needed, and calls `onTokens` with the new pair. Always save the newest pair.

## Good to know

- **The client secret is inside your APK.** Someone can extract it. That's fine for a personal app. If you publish widely, do the code exchange on a small server you control.
- **Public data only?** You can skip all of the above and use `Auth(CLIENT_ID, CLIENT_SECRET).createAsync()`.
- **Release builds:** if decoding crashes only in minified builds, add keep rules for the SDK's packages (`models`, `enums`, `events`, `endpoints.responses`).
- **Logging:** the SDK logs through SLF4J and no longer ships a logging backend. Without one you may see a one-time "no provider" warning (harmless). To see the logs, add an SLF4J binding of your choice.
