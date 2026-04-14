package net.nekocurit.group_manager_bot.config.configs

import kotlinx.serialization.Serializable

@Serializable
data class DataConfigBroadCast(
    val state: Boolean = false,
    val token: String = "",
    val chatId: Long = 0L,
    val threadId: Int? = null,
)