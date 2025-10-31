plugins {
    kotlin("multiplatform") version "2.2.20"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

kotlin {
    js {
        browser()
        binaries.library()
        useEsModules()
    }

    sourceSets {
        jsMain {
            dependencies {
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
            }
        }
    }
}

tasks.register<Copy>("prepareLibForReactNative") {
    dependsOn("jsBrowserProductionLibraryDistribution")
    from(projectDir.resolve("build/dist/js/productionLibrary")) {
        include("**/*.mjs")
    }
    into(projectDir.resolve("../app/kotlinlib"))
}