package net.nekocurit.group_manager_bot.event.hook

import net.nekocurit.group_manager_bot.event.ListenableOwner
import net.nekocurit.group_manager_bot.event.base.Event
import net.nekocurit.group_manager_bot.event.listenable.ListenerBase
import kotlin.reflect.KClass

interface IEventHook<Type: Event> {

    val priority: Int
        get() = 0

    val type: KClass<out Type>

    val owner: ListenableOwner

    fun invoke(base: ListenerBase, event: Type)
}