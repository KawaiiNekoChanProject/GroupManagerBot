package net.nekocurit.group_manager_bot.channel

import cn.rtast.rob.OneBotFactory
import net.nekocurit.group_manager_bot.GroupManagerBot

object ChannelFactorOneBot {

    suspend fun create(system: GroupManagerBot, config: ChannelConfigOneBot) = ChannelInstanceOneBot(system, config)
        .apply {
            client = OneBotFactory.createClient(
                address = config.url,
                accessToken = config.token,
                listener = ChannelOneBotListener(this)
            )
        }

}