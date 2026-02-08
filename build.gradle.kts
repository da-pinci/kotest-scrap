plugins {
    kotlin("jvm") version "2.3.0"
}

group = "da.pinci"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val kotestVersion = "6.1.0"

dependencies {
    testImplementation(kotlin("test"))
    // https://kotest.io/
    testImplementation("io.kotest:kotest-assertions-core:${kotestVersion}")
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
}