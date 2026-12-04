package cn.afeibaili.mchat

import cn.afeibaili.mchat.MChat.config
import cn.afeibaili.mchat.network.message.MessageType
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents


/**
 * ＃ 监听器
 *
 * @author AfeiBaili
 * @version 2026/12/4 10:36
 */

object MessageListener {
    fun register() {
        ServerPlayerEvents.JOIN.register { player ->
            val message: MessageType.Text =
                MessageType.Text("${player.name.string}", "加入了${config!!.name}", config!!.channel)
            MChat.client.sendMessage(message)
        }
        ServerPlayerEvents.LEAVE.register { player ->
            val message: MessageType.Text =
                MessageType.Text("${player.name.string}", "退出了${config!!.name}", config!!.channel)
            MChat.client.sendMessage(message)
        }
        ServerMessageEvents.CHAT_MESSAGE.register { pcm, sp, chat ->
            val message: MessageType.Text = MessageType.Text(
                "[${config!!.name}] ${sp.name.string}",
                pcm.signedContent(),
                config!!.channel
            )
            MChat.client.sendMessage(message)
        }
    }
}