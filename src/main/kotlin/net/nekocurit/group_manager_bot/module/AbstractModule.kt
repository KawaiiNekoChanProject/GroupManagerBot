package net.nekocurit.group_manager_bot.module

abstract class AbstractModule: Module {

    override fun init() {}

    lateinit var instance: ModuleManager

}