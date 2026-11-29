@file:Suppress("PropertyName")

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.dokka)
}

group = "com.animekun32"
version = "1.2.0-beta"

repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("reflect"))
    implementation(libs.kotlinx.json)

    implementation(libs.client.core)
    implementation(libs.client.cio)
    implementation(libs.client.auth)
    implementation(libs.client.logging)
    implementation(libs.client.content.negotiation)

    runtimeOnly(libs.logback.classic)
}

kotlin {
    jvmToolchain(11)
}