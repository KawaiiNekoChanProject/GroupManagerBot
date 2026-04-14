package net.nekocurit.group_manager_bot.utils.listener.any_message

import net.nekocurit.group_manager_bot.event.ListenableOwnerExtends.listenerSuspend
import net.nekocurit.group_manager_bot.event.events.MessageEvent
import net.nekocurit.group_manager_bot.module.AbstractModule

object AnyMessageListenerUtils {

    fun AbstractModule.onAnyMessage(
        block: suspend AnyMessageListenerContext.() -> Unit
    ) = listenerSuspend<MessageEvent> { event ->
        block(AnyMessageListenerContext(event, system))
    }

}