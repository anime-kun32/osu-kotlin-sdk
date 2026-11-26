# OAuth Tokens

Manage the token the client is currently using.

!!! tip
    Signatures are shown in their async (`suspend`) form. For the sync client, drop `suspend`; see [Async & sync](../guide/async-and-sync.md).

| Method | What it does |
|---|---|
| [`revokeToken`](#revoke-current-token) | Revokes currently authenticated token. |

---

## Revoke Current Token

```kotlin
suspend fun revokeToken()
```

Revokes currently authenticated token.

Implements endpoint: [https://osu.ppy.sh/docs/index.html#revoke-current-token](https://osu.ppy.sh/docs/index.html#revoke-current-token)
