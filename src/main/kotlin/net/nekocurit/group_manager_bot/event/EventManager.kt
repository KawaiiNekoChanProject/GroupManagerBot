package net.nekocurit.group_manager_bot.event

import net.nekocurit.group_manager_bot.GroupManagerBot
import net.nekocurit.group_manager_bot.event.ListenableOwnerExtends.getListenableItems
import net.nekocurit.group_manager_bot.event.base.Event
import net.nekocurit.group_manager_bot.event.events.ExceptionEvent
import net.nekocurit.group_manager_bot.event.hook.IEventHook
import net.nekocurit.group_manager_bot.event.hook.invoke
import net.nekocurit.group_manager_bot.event.listenable.ListenerBase
import kotlin.reflect.KClass

class EventManager(val system: GroupManagerBot) {

    private val registry = HashMap<KClass<out Event>, MutableList<IEventHook<*>>>()

    fun registerListener(listener: ListenableOwner, noSort: Boolean = false) {
        listener.getListenableItems().forEach { hook ->
            registry.getOrPut(hook.type) { mutableListOf() }.add(hook)
        }

        if (!noSort) sortListener()
    }

    fun sortListener() {
        registry.values.forEach { hooks ->
            hooks.sortByDescending { it.priority }
        }
    }

    fun unregisterListener(owner: ListenableOwner) {
        registry.values.forEach { hooks ->
            hooks.removeIf {
                it.owner == owner
            }
        }
    }

    fun unregisterAllListeners() = registry.clear()

    fun callEvent(event: Event) {
        val base = ListenerBase(system)

        runCatching {
            registry[event::class]
                ?.forEach { target ->
                    target.invoke(base, event)
                }
        }
            .onFailure { e ->
                if (event !is ExceptionEvent) callEvent(ExceptionEvent(event, e))
                system.logger.error("下发事件(${event.javaClass.name})时发生异常", e)
            }
    }

}