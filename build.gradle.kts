@file:Suppress("PropertyName")

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.dokka)
    `java-library`
    `maven-publish`
}

group = "com.animekun32"
version = "1.2.0-beta"

repositories {
    mavenCentral()
}

dependencies {
    // JSON types are part of the public API (Mod.settings, Score.match, ...), so consumers need them too.
    api(libs.kotlinx.json)

    implementation(kotlin("reflect"))

    implementation(libs.client.core)
    implementation(libs.client.cio)
    implementation(libs.client.auth)
    implementation(libs.client.logging)
    implementation(libs.client.content.negotiation)

    // Logging backend for tests only. Apps (Android especially) should pick their own SLF4J binding.
    testRuntimeOnly(libs.logback.classic)

    testImplementation(kotlin("test"))
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.kotlinx.coroutines.test)
}

tasks.test {
    useJUnitPlatform()

    // The tests in com.animekun32.endpoints (and TesteTest) call the real osu! API and need credentials.
    // Run them with: ./gradlew test -PliveTests
    if (!project.hasProperty("liveTests")) {
        exclude("com/animekun32/endpoints/**", "com/animekun32/TesteTest.class")
    }
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "osukdk"
            from(components["java"])
        }
    }
}

kotlin {
    jvmToolchain(11)
}
