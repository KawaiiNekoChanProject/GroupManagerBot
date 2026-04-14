package net.nekocurit.group_manager_bot.utils.big_model

import io.ktor.client.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.bearerAuth
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

class BigModel(token: String) {
    val client = HttpClient {
        defaultRequest {
            url("https://open.bigmodel.cn")
            bearerAuth(token)
        }
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
            })
        }
    }
}