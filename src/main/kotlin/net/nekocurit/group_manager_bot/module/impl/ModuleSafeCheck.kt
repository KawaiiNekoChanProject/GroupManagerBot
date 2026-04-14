package net.nekocurit.group_manager_bot.module.impl

import cn.rtast.rob.enums.SegmentType
import cn.rtast.rob.event.raw.message.ArrayMessage
import net.nekocurit.group_manager_bot.module.AbstractModule
import net.nekocurit.group_manager_bot.utils.big_model.BigModel
import net.nekocurit.group_manager_bot.utils.big_model.extensions.safeCheck
import net.nekocurit.group_manager_bot.utils.listener.any_message.AnyMessageListenerUtils.onAnyMessage
import net.nekocurit.group_manager_bot.utils.listener.config_update.ConfigUpdateListenerUtils.onConfigWrite
import kotlin.time.Duration.Companion.days

class ModuleSafeCheck: AbstractModule() {

    companion object {
        val BAN_TYPE = arrayOf("涉政")
    }

    lateinit var bigModel: BigModel

    override fun init() {
        onConfigWrite {
            bigModel = BigModel(readModuleConfigOrWrite("big_model_key", ""))
        }
        onAnyMessage {
            val text = message.toFormattedText()

            bigModel.safeCheck(text).forEach { state ->
                system.logger.info("[违规消息检测] $senderId($senderName) > $text  ${state.level} ${state.type}")
                if (BAN_TYPE.any { state.type.joinToString().contains(it) }) {
                    revoke()
                    mute(30.days)
                }
            }
        }
    }

    fun List<ArrayMessage>.toFormattedText() = this
        .joinToString("") {
            when (it.type) {
                SegmentType.text -> it.data.text ?: ""
                SegmentType.at -> "<@${it.data.name ?: it.data.qq ?: "未知"}>"
                SegmentType.json, SegmentType.xml -> it.data.data ?: ""
                else -> ""
            }
        }
        .trim()
}