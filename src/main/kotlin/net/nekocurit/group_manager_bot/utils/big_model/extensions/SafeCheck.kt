package net.nekocurit.group_manager_bot.utils.big_model.extensions

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import net.nekocurit.group_manager_bot.utils.big_model.BigModel

suspend fun BigModel.safeCheck(message: String) = client.post("/api/paas/v4/moderations") {
    contentType(ContentType.Application.Json)
    setBody(Request(input = message))
}.body<Respond>().results

@Serializable
data class Request(
    val model: String = "moderation",
    val input: String
)

@Serializable
data class Respond(
    val created: Long,
    @SerialName("request_id")
    val requestId: String,
    @SerialName("result_list")
    val results: List<State>
) {
    @Serializable
    data class State(
        @SerialName("content_type")
        val contentType: String,
        @SerialName("risk_level")
        val level: RiskLevel,
        @SerialName("risk_type")
        val type: List<String>
    )

    @Serializable
    enum class RiskLevel {
        @SerialName("PASS")
        Pass,
        @SerialName("REVIEW")
        Review,
        @SerialName("REJECT")
        Reject
    }
}