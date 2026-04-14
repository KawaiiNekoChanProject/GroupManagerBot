package net.nekocurit.group_manager_bot.utils.listener.any_message

import net.nekocurit.group_manager_bot.GroupManagerBot
import net.nekocurit.group_manager_bot.event.events.MessageEvent
import net.nekocurit.group_manager_bot.utils.listener.ListenerContext
import kotlin.time.Duration

class AnyMessageListenerContext(
    val event: MessageEvent,
    system: GroupManagerBot
): ListenerContext(system) {
    val action by lazy { event.event.action }
    val groupId by lazy { event.event.groupId }
    val senderId by lazy { event.event.sender.userId }
    val senderName by lazy { event.event.sender.name }
    val message by lazy { event.event.message }

    suspend fun revoke() = action.revokeMessage(event.event.messageId)
    suspend fun kick(rejectJoinRequest: Boolean = false) = action.kickGroupMember(groupId, senderId, rejectJoinRequest)
    suspend fun mute(duration: Duration) = action.setGroupBan(groupId, senderId, duration)
}