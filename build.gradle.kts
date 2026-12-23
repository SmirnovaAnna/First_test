plugins {
    id("java")
    kotlin("jvm")
}

repositories {
    mavenCentral()
}

dependencies {
    // Source: https://mvnrepository.com/artifact/org.junit.jupiter/junit-jupiter
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.3")

    // Source: https://mvnrepository.com/artifact/com.codeborne/selenide
    testImplementation("com.codeborne:selenide:7.13.0")
    testImplementation(kotlin("stdlib-jdk8"))
    testImplementation("net.datafaker:datafaker:2.5.3")


}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(17)
}