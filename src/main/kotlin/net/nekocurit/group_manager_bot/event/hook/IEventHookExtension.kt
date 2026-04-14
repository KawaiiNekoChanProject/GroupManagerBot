package net.nekocurit.group_manager_bot.event.hook

import net.nekocurit.group_manager_bot.event.listenable.ListenerBase
import kotlin.reflect.cast

fun IEventHook<*>.invoke(base: ListenerBase, e: Any) = invoke(base, type.cast(e))