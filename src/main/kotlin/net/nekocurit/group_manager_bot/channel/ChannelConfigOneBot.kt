package net.nekocurit.group_manager_bot.channel

import kotlinx.serialization.Serializable

@Serializable
class ChannelConfigOneBot(
    val url: String = "ws://localhost:3001",
    val token: String = "",
    val groups: List<Long> = emptyList(),
)