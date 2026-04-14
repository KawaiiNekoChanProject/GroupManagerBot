package net.nekocurit.group_manager_bot.event.hook

import net.nekocurit.group_manager_bot.event.ListenableOwner
import net.nekocurit.group_manager_bot.event.listenable.ListenerBase
import net.nekocurit.group_manager_bot.event.base.Event
import kotlin.reflect.KClass

open class EventHook<Type: Event>(
    override val priority: Int = 0,
    val function: ListenerBase.(Type) -> Unit,
    override val type: KClass<Type>,
    override val owner: ListenableOwner
): IEventHook<Type> {

    override fun invoke(base: ListenerBase, event: Type) {
        function.invoke(base, event)
    }
}