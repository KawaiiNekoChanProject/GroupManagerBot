package net.nekocurit.group_manager_bot.utils

import kotlinx.coroutines.runBlocking

fun addShutdownHook(block: suspend () -> Unit) {
    Runtime.getRuntime().addShutdownHook(Thread { runBlocking { block()} })
}