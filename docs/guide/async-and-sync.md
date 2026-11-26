# Async & sync

`Auth` gives you two kinds of client. They have the **same method names and parameters**; only the calling style differs.

=== "Async (Kotlin)"

    `createAsync()` returns an `OsuSDK` whose methods are `suspend` functions. Call them from a coroutine.

    ```kotlin
    val api = Auth(YOUR_CLIENT_ID, YOUR_CLIENT_SECRET).createAsync()

    suspend fun main() {
        val user = api.getUser(21009314)
        println(user.username)
    }
    ```

=== "Sync (Java / blocking)"

    `createSync()` returns an `OsuSDKSync` whose methods block until the response arrives.

    ```kotlin
    val api = Auth(YOUR_CLIENT_ID, YOUR_CLIENT_SECRET).createSync()

    val user = api.getUser(21009314)
    println(user.username)
    ```

!!! tip "Reading the endpoint pages"
    Every signature in the [endpoint pages](../endpoints/index.md) is shown in its async form (`suspend fun ...`).
    For the sync client, just drop `suspend`.

!!! note "Using `.create()`"
    Some older examples call `.create()` on `Auth`. Prefer the explicit `createAsync()` / `createSync()`; they make it obvious which client you are getting.
