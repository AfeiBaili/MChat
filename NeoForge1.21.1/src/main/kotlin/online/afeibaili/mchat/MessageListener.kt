package online.afeibaili.mchat

import cn.afeibaili.mchat.network.message.MessageType
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.neoforge.event.ServerChatEvent
import net.neoforged.neoforge.event.entity.player.PlayerEvent
import online.afeibaili.mchat.MChat.config


/**
 * # 消息监听器
 *
 * @author AfeiBaili
 * @version 2026/7/18 20:25
 */

class MessageListener {
    @SubscribeEvent
    fun onMessage(event: ServerChatEvent) {
        val message: MessageType.Text =
            MessageType.Text("[${config!!.name}] ${event.username}", event.message.string, config!!.channel)
        MChat.client.sendMessage(message)
    }

    @SubscribeEvent
    fun onPlayerLoginIn(event: PlayerEvent.PlayerLoggedInEvent) {
        val message: MessageType.Text =
            MessageType.Text("${event.entity.name.string}", "加入了${config!!.name}", config!!.channel)
        MChat.client.sendMessage(message)
    }

    @SubscribeEvent
    fun onPlayerLoginOut(event: PlayerEvent.PlayerLoggedOutEvent) {
        val message: MessageType.Text =
            MessageType.Text("${event.entity.name.string}", "退出了${config!!.name}", config!!.channel)
        MChat.client.sendMessage(message)
    }
}