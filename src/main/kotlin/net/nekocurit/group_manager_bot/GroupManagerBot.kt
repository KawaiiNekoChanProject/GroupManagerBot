package net.nekocurit.group_manager_bot

import kotlinx.coroutines.awaitCancellation
import net.nekocurit.group_manager_bot.channel.ChannelFactorOneBot
import net.nekocurit.group_manager_bot.channel.ChannelInstanceOneBot
import net.nekocurit.group_manager_bot.config.ConfigManager
import net.nekocurit.group_manager_bot.database.DataBaseManager
import net.nekocurit.group_manager_bot.event.EventManager
import net.nekocurit.group_manager_bot.module.ModuleManager
import net.nekocurit.group_manager_bot.module.impl.ModuleSafeCheck
import net.nekocurit.group_manager_bot.utils.addShutdownHook
import org.slf4j.Logger
import org.slf4j.LoggerFactory

class GroupManagerBot {

    @JvmField
    val logger: Logger = LoggerFactory.getLogger("GroupManagerBot")

    val configManager = ConfigManager(this)
    val databaseManager = DataBaseManager(this)
    val eventManager = EventManager(this)
    val moduleManager = ModuleManager(this)
    lateinit var channel: ChannelInstanceOneBot

    suspend fun launch() {
        configManager.readConfig()
        databaseManager.connect()

        moduleManager.register(ModuleSafeCheck::class.java)

        configManager.writeConfig()
        channel = ChannelFactorOneBot.create(this, configManager.configs.channel)

        addShutdownHook { shutdown() }
        awaitCancellation()
    }

    suspend fun shutdown() {
        channel.dispose()
        eventManager.unregisterAllListeners()
    }
}