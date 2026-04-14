package net.nekocurit.group_manager_bot.event.events

import cn.rtast.rob.event.raw.message.GroupMessage
import net.nekocurit.group_manager_bot.event.base.Event

class MessageEvent(
    val event: GroupMessage
): Event()