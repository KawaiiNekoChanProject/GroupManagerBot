package net.nekocurit.group_manager_bot.event.events

import net.nekocurit.group_manager_bot.config.configs.DataConfigRoot
import net.nekocurit.group_manager_bot.event.base.Event

class ConfigUpdateEvent(val config: DataConfigRoot): Event() {

    fun readModuleConfigOrNull(key: String) = config.module[key]

    fun readModuleConfigOrWrite(key: String, default: String) = readModuleConfigOrNull(key)
        ?: let {
            config.module[key] = default
            return@let default
        }
}