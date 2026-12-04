package cn.afeibaili.mchat

import cn.afeibaili.mchat.config.ClientConfig
import cn.afeibaili.mchat.config.ConfigLoader
import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.HoverEvent
import net.minecraft.network.chat.Style
import net.minecraft.server.MinecraftServer

object MChat : ModInitializer {
    val client = MChatClient(ClientHandler())
    var server: MinecraftServer? = null
    var config: ClientConfig? = null
    var style: Style = Style.EMPTY.withColor(0xAAAAAA)
    val hoverStyle: Style =
        Style.EMPTY.withColor(0x3D00A6)
            .withHoverEvent(
                HoverEvent(
                    HoverEvent.Action.SHOW_TEXT, Component.literal("打开图片链接")
                )
            )


    override fun onInitialize() {
        Command.register()
        MessageListener.register()
        serverRegister()
    }

    fun restartMchat(): Boolean {
        config = ConfigLoader.loadClient()
        client.restart(config ?: return false)
        return true
    }

    fun serverRegister() {
        ServerLifecycleEvents.SERVER_STARTING.register {
            server = it
            config = ConfigLoader.loadClient()
            System.out.println(config.toString())
            client.start(config!!)
        }
        ServerLifecycleEvents.SERVER_STOPPING.register {
            client.stop()
        }
    }
}