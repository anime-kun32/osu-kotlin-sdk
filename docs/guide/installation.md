# Installation

## Requirements

- JDK 11 or newer
- [Kotlin Coroutines](https://github.com/Kotlin/kotlinx.coroutines) if you use the async client (Kotlin)

## Gradle (JitPack)

OsuKDK is not on Maven Central. [JitPack](https://jitpack.io) builds it straight from GitHub.

```kotlin
// settings.gradle.kts, inside dependencyResolutionManagement { repositories { ... } }
// (or the repositories block of an older build.gradle.kts)
maven("https://jitpack.io")
```

```kotlin
// app/build.gradle.kts
implementation("com.github.anime-kun32:osu-kotlin-sdk:master-SNAPSHOT")
```

!!! tip "Pin a version"
    `master-SNAPSHOT` always means the latest commit, and Gradle caches it for about a day (`./gradlew --refresh-dependencies` forces an update).
    For something stable use a git tag (for example `v1.2.0-beta`) or a commit hash instead.

## Maven

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependency>
    <groupId>com.github.anime-kun32</groupId>
    <artifactId>osu-kotlin-sdk</artifactId>
    <version>master-SNAPSHOT</version>
</dependency>
```

## Imports

Every package lives under `com.animekun32`:

| Package | What's in it |
|---|---|
| `com.animekun32.credentials` | `Auth` |
| `com.animekun32.enums` | `Ruleset`, `Scopes`, `Version`, `TopicPinType`, ... |
| `com.animekun32.models.*` | `User`, `Score`, `Beatmapset`, `Mod`, ... |
| `com.animekun32.exceptions` | the [errors](errors.md) |
| `com.animekun32.sdk` | `OsuSDK` (async) and `OsuSDKSync` |

```kotlin
import com.animekun32.credentials.Auth
import com.animekun32.enums.Ruleset
import com.animekun32.enums.Scopes
```

!!! info "Changed in 1.2.0"
    Packages used to be `models`, `enums`, `credentials` and so on, with no common prefix. If you used an older version, add the `com.animekun32.` prefix to your imports.

Next: [Authentication](authentication.md).
