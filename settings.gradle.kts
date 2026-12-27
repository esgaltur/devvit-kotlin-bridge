rootProject.name = "devvit-kotlin-bridge"

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    // Project-level repositories stay allowed: the Kotlin/Wasm plugin adds its own for Node.js.
    repositories {
        mavenCentral()
    }
}
