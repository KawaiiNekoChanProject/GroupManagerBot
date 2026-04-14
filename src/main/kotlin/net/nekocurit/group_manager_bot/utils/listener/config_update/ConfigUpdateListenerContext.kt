package net.nekocurit.group_manager_bot.utils.listener.config_update

import net.nekocurit.group_manager_bot.GroupManagerBot
import net.nekocurit.group_manager_bot.event.events.ConfigUpdateEvent
import net.nekocurit.group_manager_bot.utils.listener.ListenerContext

class ConfigUpdateListenerContext(
    val event: ConfigUpdateEvent,
    system: GroupManagerBot
): ListenerContext(system) {

    fun readModuleConfigOrNull(key: String) = event.readModuleConfigOrNull(key)
    fun readModuleConfigOrWrite(key: String, default: String) = event.readModuleConfigOrWrite(key, default)

}