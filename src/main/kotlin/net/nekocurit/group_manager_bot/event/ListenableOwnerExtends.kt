package net.nekocurit.group_manager_bot.event

import kotlinx.coroutines.runBlocking
import net.nekocurit.group_manager_bot.event.base.Event
import net.nekocurit.group_manager_bot.event.hook.EventHook
import net.nekocurit.group_manager_bot.event.listenable.ListenerBase

object ListenableOwnerExtends {
    inline fun <reified Type: Event> ListenableOwner.listener(priority: Int = 0, noinline function: ListenerBase.(Type) -> Unit) {
        ListenableOwnerStaticStorage[this].add(EventHook(priority, function, Type::class, this))
    }

    inline fun <reified Type: Event> ListenableOwner.listenerSuspend(priority: Int = 0, noinline function: suspend ListenerBase.(Type) -> Unit) {
        ListenableOwnerStaticStorage[this].add(EventHook(priority, { event -> runBlocking { function(event) } }, Type::class, this))
    }

    fun ListenableOwner.getListenableItems() = ListenableOwnerStaticStorage[this]
}
