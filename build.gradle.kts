import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.api.tasks.testing.Test

plugins {
    id("java")
    kotlin("jvm")
    id("io.qameta.allure") version "4.3.1"
}

val allureVersion = "2.35.5"
val allureReportVersion = "2.35.1"

allure {
    report {
        version.set(allureReportVersion)
        dependsOnTests.set(false)
    }
    adapter {
        aspectjWeaver.set(true)
        aspectjVersion.set("1.9.26")
        frameworks {
            junit5 {
                adapterVersion.set(allureVersion)
            }
        }
    }
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.3")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    testImplementation("com.codeborne:selenide:7.13.0")
    testImplementation(kotlin("stdlib-jdk8"))
    testImplementation("net.datafaker:datafaker:2.5.3")

    testImplementation("io.qameta.allure:allure-jupiter:$allureVersion")
    testImplementation("io.qameta.allure:allure-selenide:$allureVersion")
}

kotlin {
    jvmToolchain(17)
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
    systemProperty("file.encoding", "UTF-8")
    systemProperty("junit.jupiter.extensions.autodetection.enabled", "true")
    systemProperty(
        "allure.results.directory",
        layout.buildDirectory.dir("allure-results").get().asFile.absolutePath
    )
}

tasks.named<Test>("test") { }

tasks.register<Test>("cartTest") {
    useJUnitPlatform {
        includeTags("cart")
    }
}

tasks.register<Test>("positiveTest") {
    useJUnitPlatform {
        includeTags("positive")
    }
}