plugins {
    kotlin("jvm") version "2.3.0"
}

group = "da.pinci"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val kotestVersion = "6.1.0"
val mockkVersion = "1.14.9"

dependencies {
    testImplementation(kotlin("test"))
    // https://kotest.io/
    testImplementation("io.kotest:kotest-assertions-core:${kotestVersion}")
    // https://mockk.io/
    testImplementation("io.mockk:mockk:${mockkVersion}")
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
}