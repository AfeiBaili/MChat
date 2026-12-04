package online.afeibaili.mchat

import cn.afeibaili.mchat.ClientCallback
import cn.afeibaili.mchat.config.ClientConfig
import cn.afeibaili.mchat.network.ClientBootstrap
import cn.afeibaili.mchat.network.message.MessageType
import cn.afeibaili.mchat.network.message.MessageType.Companion.fromString
import net.minecraft.network.chat.ClickEvent
import net.minecraft.network.chat.Component
import online.afeibaili.mchat.MChat.hoverStyle
import online.afeibaili.mchat.MChat.server
import online.afeibaili.mchat.MChat.style


/**
 * # 客户端处理器
 *
 * @author AfeiBaili
 * @version 2026/12/3 21:03
 */

class ClientHandler : ClientCallback() {
    override fun connect(context: ClientBootstrap) {
        val config: ClientConfig = MChat.config!!
        MChat.client.sendMessage(MessageType.Text(config.name, "已连接MChat服务器", config.channel))
    }

    override fun disconnect(context: ClientBootstrap) {
        val config: ClientConfig = MChat.config!!
        MChat.client.sendMessage(MessageType.Text(config.name, "已断开MChat服务器", config.channel))
    }

    override fun receiveMessage(message: MessageType) {
        val type = fromString(message.toString())
        if (type is MessageType.Text) {
            sendTextToPlayer(type)
        } else if (type is MessageType.Image) {
            sendImageToPlayer(type)
        }
    }

    private fun sendTextToPlayer(message: MessageType) {
        server?.playerList?.players?.forEach { player ->
            player.sendSystemMessage(Component.literal("${message.source}: ${message.content}").setStyle(style))
        }
    }

    private fun sendImageToPlayer(message: MessageType) {
        server?.playerList?.players?.forEach { player ->
            player.sendSystemMessage(
                Component.literal("${message.source}: ").setStyle(style).append(
                    Component.literal("[图片]").withStyle(
                        hoverStyle.withClickEvent(
                            ClickEvent(ClickEvent.Action.OPEN_URL, message.content)
                        )
                    )
                )
            )
        }
    }
}