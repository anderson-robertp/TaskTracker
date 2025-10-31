plugins {
    kotlin("jvm") version "2.2.20"
    id("application")
}

group = "org.example"
version = "1.0-SNAPSHOT"


java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

application {
    mainClass.set("tasktracker.TaskApp")
}

tasks.test {
    useJUnitPlatform()
}