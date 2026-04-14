package net.nekocurit.group_manager_bot.utils.listener.config_update

import net.nekocurit.group_manager_bot.event.ListenableOwner
import net.nekocurit.group_manager_bot.event.ListenableOwnerExtends.listenerSuspend
import net.nekocurit.group_manager_bot.event.events.ConfigUpdateEvent

object ConfigUpdateListenerUtils {
    fun ListenableOwner.onConfigWrite(
        block: suspend ConfigUpdateListenerContext.(event: ConfigUpdateEvent) -> Unit
    ) {
        listenerSuspend<ConfigUpdateEvent> { event ->
            block(ConfigUpdateListenerContext(event, system), event)
        }
    }
}