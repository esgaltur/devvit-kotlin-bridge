import groovy.json.JsonSlurper
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

// The Kotlin half. `npm run build` publishes it into maven/, a Maven repository inside the npm package.
plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.serialization)
    `maven-publish`
}

group = "io.github.esgaltur"
// One version for both halves, from package.json.
version = (JsonSlurper().parseText(providers.fileContents(layout.projectDirectory.file("package.json")).asText.get()) as Map<*, *>)["version"] as String

kotlin {
    jvmToolchain(21)

    // For the tests of games that run on the JVM.
    jvm()

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        nodejs()
    }

    sourceSets {
        commonMain.dependencies {
            api(libs.kotlinx.serialization.json)
            api(libs.kotlinx.coroutines.core)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.kotlinx.coroutines.test)
        }
        wasmJsMain.dependencies {
            implementation(libs.kotlinx.browser)
        }
    }
}

publishing {
    repositories {
        maven {
            name = "npmPackage"
            url = uri(layout.projectDirectory.dir("maven"))
        }
    }
    publications.withType<MavenPublication> {
        pom {
            name = "devvit-kotlin-bridge"
            description = "What a Kotlin/Wasm game needs to run inside a Reddit post (Devvit Web)"
            url = "https://github.com/esgaltur/devvit-kotlin-bridge"
            licenses {
                license {
                    name = "BSD-3-Clause"
                    url = "https://opensource.org/license/bsd-3-clause"
                }
            }
            scm { url = "https://github.com/esgaltur/devvit-kotlin-bridge" }
        }
    }
}
