package net.nekocurit.group_manager_bot.event

import net.nekocurit.group_manager_bot.event.base.Event
import net.nekocurit.group_manager_bot.event.hook.IEventHook
import java.util.*

object ListenableOwnerStaticStorage {
    val listenable = WeakHashMap<ListenableOwner, MutableList<IEventHook<out Event>>>()

    operator fun get(owner: ListenableOwner): MutableList<IEventHook<out Event>> = listenable.getOrPut(owner) { mutableListOf() }
}