plugins {
    kotlin("jvm") version "2.3.21"
    id("io.ktor.plugin") version "3.6.0"

    application
}

application {
    mainClass.set("org.orbit.ClientKt")
}

tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_25)
    }
}

group = "org.orbit"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.ktor:ktor-client-core:3.6.0")
    implementation("io.ktor:ktor-client-cio:3.6.0")
    implementation("io.ktor:ktor-client-websockets:3.6.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.12.0-RC")
    runtimeOnly("org.slf4j:slf4j-simple:2.0.19")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
