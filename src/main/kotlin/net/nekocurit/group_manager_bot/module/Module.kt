package net.nekocurit.group_manager_bot.module

import net.nekocurit.group_manager_bot.event.ListenableOwner

interface Module: ListenableOwner {
    fun init()
}