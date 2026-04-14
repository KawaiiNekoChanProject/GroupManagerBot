package net.nekocurit.group_manager_bot.channel

import cn.rtast.rob.BotInstance
import net.nekocurit.group_manager_bot.GroupManagerBot

class ChannelInstanceOneBot(val system: GroupManagerBot, val config: ChannelConfigOneBot) {

    lateinit var account: String
    lateinit var client: BotInstance

    suspend fun dispose() {
        client.disposeBot()
    }
}