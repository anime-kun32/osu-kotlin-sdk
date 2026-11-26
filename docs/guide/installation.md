# Installation

## Requirements

- JDK 11 or newer
- [Kotlin Coroutines](https://github.com/Kotlin/kotlinx.coroutines) if you use the async client (Kotlin)

## Gradle (Kotlin DSL)

```kotlin
implementation("io.github.vinnih-1:osukdk:1.1.0-beta")
```

## Maven

```xml
<dependency>
    <groupId>io.github.vinnih-1</groupId>
    <artifactId>osukdk</artifactId>
    <version>1.1.0-beta</version>
</dependency>
```

!!! warning "Which version has what?"
    `1.1.0-beta` is the last version published to Maven Central by the original author.
    Everything marked **1.2.0** in these docs (new endpoints, updated models) only exists
    when you build from source or from a fork.

## Building from a fork (JitPack)

If you use a fork that has a git tag (say `v1.2.0-beta`), [JitPack](https://jitpack.io) can build it for you:

```kotlin
repositories {
    mavenCentral()
    maven("https://jitpack.io")
}

dependencies {
    implementation("com.github.YOUR_GITHUB_USER:osu-kotlin-sdk:v1.2.0-beta")
}
```

Next: [Authentication](authentication.md).
