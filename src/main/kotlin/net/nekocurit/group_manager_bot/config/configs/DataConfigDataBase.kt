package net.nekocurit.group_manager_bot.config.configs

import kotlinx.serialization.Serializable

@Serializable
class DataConfigDataBase(
    val url: String = "jdbc:sqlite:data.db",
    val driver: String = "org.sqlite.JDBC",
    val user: String = "",
    val password: String = ""
)