package net.nekocurit.group_manager_bot

import kotlinx.coroutines.runBlocking

object GroupManagerBotLoader {

    @JvmStatic
    fun main(vararg args: String) {
        runBlocking {
            GroupManagerBot().launch()
        }
    }

}