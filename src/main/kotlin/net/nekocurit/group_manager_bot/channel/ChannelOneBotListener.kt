package net.nekocurit.group_manager_bot.channel

import cn.rtast.rob.event.raw.message.GroupMessage
import cn.rtast.rob.event.raw.onebot.RawConnectEvent
import cn.rtast.rob.onebot.OneBotListener
import net.nekocurit.group_manager_bot.event.events.MessageEvent

class ChannelOneBotListener(val base: ChannelInstanceOneBot): OneBotListener {

    override suspend fun onConnectEvent(event: RawConnectEvent) {
        base.account = event.action.getLoginInfo().userId.toString()
    }

    override suspend fun onGroupMessage(message: GroupMessage) {
        if (base.config.groups.contains(message.groupId)) {
            base.system.eventManager.callEvent(MessageEvent(message))
        }
    }

}