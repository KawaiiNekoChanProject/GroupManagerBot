package net.nekocurit.group_manager_bot.module

import net.nekocurit.group_manager_bot.GroupManagerBot
import net.nekocurit.group_manager_bot.event.ListenableOwner

class ModuleManager(val system: GroupManagerBot): ListenableOwner {

    @JvmField
    val modules = mutableSetOf<AbstractModule>()

    fun register(clazz: Class<out AbstractModule>) {
        val instance = clazz.getConstructor().newInstance()
        instance.instance = this
        instance.init()
        system.eventManager.registerListener(instance)
        modules += instance
    }

    init {
        system.eventManager.registerListener(this)
    }

}