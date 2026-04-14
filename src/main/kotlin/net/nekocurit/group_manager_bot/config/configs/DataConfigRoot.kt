package net.nekocurit.group_manager_bot.config.configs

import kotlinx.serialization.Serializable
import net.nekocurit.group_manager_bot.channel.ChannelConfigOneBot

@Serializable
class DataConfigRoot(
    val channel: ChannelConfigOneBot = ChannelConfigOneBot(),
    val database: DataConfigDataBase = DataConfigDataBase(),
    val module: MutableMap<String, String> = mutableMapOf()
)
