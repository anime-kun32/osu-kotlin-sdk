# Errors

The client turns these HTTP statuses into exceptions:

| Status | Exception | Usual cause |
|---|---|---|
| 401 | `AuthenticationException` | Wrong client ID/secret, or an expired/invalid token. |
| 403 | `ScopeMissingException` | The endpoint needs a scope you didn't request. The message lists your current scopes. |
| 404 | `InformationNotFoundException` | The user, beatmap, etc. doesn't exist. The message contains the URL. |
| 429 | `TooManyRequestsException` | You are sending requests too fast. |

```kotlin
try {
    val user = api.getUser(21009314)
} catch (e: InformationNotFoundException) {
    println("No such user")
} catch (e: TooManyRequestsException) {
    delay(5_000) // back off, then retry
}
```

!!! warning "Other statuses aren't mapped"
    The SDK does not currently turn other failures (for example 422 validation errors or 5xx server errors) into dedicated exceptions.
    They may show up as a decoding error from the response body instead. If you hit an unexpected `SerializationException`, the request itself probably failed.

## Rate limits

osu! rate-limits API clients. Cache results you reuse, avoid tight loops, and back off when you see `TooManyRequestsException`.
