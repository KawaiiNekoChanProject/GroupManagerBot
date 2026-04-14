plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.serialization)

    application
}

group = "net.nekocurit.group_manager_bot"
version = "1.0"

repositories {
    mavenCentral()
    maven("https://repo.maven.rtast.cn/releases")
    maven("https://repo.maven.rtast.cn/snapshots")
}

dependencies {
    // Logger
    implementation(libs.slf4j.api)
    implementation(libs.log4j.core)
    implementation(libs.log4j.slf4j2.impl)

    // App Connection
    implementation(libs.ronebot)

    // Config
    implementation(libs.kaml)

    // Database
    implementation(libs.exposed.core)
    implementation(libs.exposed.dao)
    implementation(libs.exposed.jdbc)
    implementation(libs.exposed.time)
    implementation(libs.sqlite.jdbc)
    implementation(libs.mysql.connector.j)

    // Ktor
    implementation(platform(libs.ktor.bom))
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.java)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.serialization.kotlinx.json)

    // Utils
    implementation(libs.bucket4j)
}

application {
    mainClass.set("net.nekocurit.group_manager_bot.GroupManagerBotLoader")
}