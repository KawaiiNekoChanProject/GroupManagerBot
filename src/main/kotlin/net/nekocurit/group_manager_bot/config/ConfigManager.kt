package net.nekocurit.group_manager_bot.config

import com.charleskorn.kaml.Yaml
import net.nekocurit.group_manager_bot.GroupManagerBot
import net.nekocurit.group_manager_bot.config.configs.DataConfigRoot
import net.nekocurit.group_manager_bot.event.events.ConfigUpdateEvent
import java.io.File
import java.nio.charset.StandardCharsets
import java.nio.file.Paths

class ConfigManager(val system: GroupManagerBot) {

    val file: File = Paths.get("config.yml").toFile()
    lateinit var configs: DataConfigRoot

    fun readConfig() {
        configs = if (file.exists()) {
            Yaml.default.decodeFromString(
                deserializer = DataConfigRoot.serializer(),
                string = file.readText(
                    charset = StandardCharsets.UTF_8
                )
            )
        } else {
            DataConfigRoot()
        }
    }

    fun writeConfig() {
        system.eventManager.callEvent(ConfigUpdateEvent(configs))

        file.writeText(
            text = Yaml.default.encodeToString(
                serializer = DataConfigRoot.serializer(),
                value = configs
            ),
            charset = StandardCharsets.UTF_8
        )
    }

}
