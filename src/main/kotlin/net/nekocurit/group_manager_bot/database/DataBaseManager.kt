package net.nekocurit.group_manager_bot.database

import net.nekocurit.group_manager_bot.GroupManagerBot
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

class DataBaseManager(
    val base: GroupManagerBot
) {
    lateinit var database: Database

    fun connect() {
        database = Database.connect(
            url = base.configManager.configs.database.url,
            user = base.configManager.configs.database.user,
            driver = base.configManager.configs.database.driver,
            password = base.configManager.configs.database.password
        )
        transaction(database) {
            // SchemaUtils.create()
        }
    }

}