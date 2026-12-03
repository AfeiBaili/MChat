package online.afeibaili.mchat

import cn.afeibaili.mchat.MChatClient
import cn.afeibaili.mchat.config.ClientConfig
import cn.afeibaili.mchat.config.ConfigLoader
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.HoverEvent
import net.minecraft.network.chat.Style
import net.minecraft.network.chat.TextColor
import net.minecraft.server.MinecraftServer
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.common.Mod
import net.neoforged.neoforge.common.NeoForge
import net.neoforged.neoforge.event.server.ServerStartingEvent
import net.neoforged.neoforge.event.server.ServerStoppingEvent
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger

@Mod(MChat.ID)
object MChat {
    const val ID = "mchat"
    val logger: Logger = LogManager.getLogger(ID)
    var server: MinecraftServer? = null
    var client: MChatClient = MChatClient(ClientHandler())
    var config: ClientConfig? = null
    var style: Style = Style.EMPTY.withColor(TextColor.parseColor("#AAAAAA").result().get())
    val hoverStyle: Style = Style.EMPTY
        .withColor(TextColor.parseColor("#3D00A6").result().get())
        .withHoverEvent(HoverEvent(HoverEvent.Action.SHOW_TEXT, Component.literal("打开图片链接")))

    init {
        NeoForge.EVENT_BUS.register(this)
        NeoForge.EVENT_BUS.register(MessageListener())
        NeoForge.EVENT_BUS.register(Command())
    }

    fun restartMchat(): Boolean {
        config = ConfigLoader.loadClient()
        if (config == null) return false
        client.restart(config!!)
        return true
    }

    @SubscribeEvent
    fun onServerStarting(event: ServerStartingEvent) {
        server = event.server
        config = ConfigLoader.loadClient()
        client.start(config!!)
    }

    @SubscribeEvent
    fun onServerStopping(event: ServerStoppingEvent) {
        client.stop()
    }
}
