package net.nekocurit.group_manager_bot.event.events

import net.nekocurit.group_manager_bot.event.base.Event

class ExceptionEvent(val event: Event, val e: Throwable): Event()