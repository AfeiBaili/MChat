package cn.afeibaili.mchat

import com.mojang.brigadier.arguments.StringArgumentType
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback
import net.minecraft.ChatFormatting
import net.minecraft.commands.Commands
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.MutableComponent
import net.minecraft.network.chat.Style
import net.minecraft.network.chat.TextColor


/**
 * # 命令类
 *
 * @author AfeiBaili
 * @version 2026/12/4 10:33
 */

object Command {
    fun register() {
        CommandRegistrationCallback.EVENT.register { dispatcher, builder, command ->
            dispatcher.register(
                Commands.literal("mchat")
                    .requires { it.hasPermission(3) }
                    .then(
                        Commands.literal("reload").executes {
                            val restartMchat: Boolean = MChat.restartMchat()
                            return@executes if (restartMchat) {
                                it.source.sendSuccess({ Component.literal("重启成功") }, true)
                                0
                            } else {
                                it.source.sendFailure(Component.literal("无法加载配置文件，请检查配置文件"))
                                1
                            }
                        })
                    .then(
                        Commands.literal("colors")
                            .then(
                                Commands.argument("hexcolor", StringArgumentType.greedyString())
                                    .executes { it ->
                                        val text: String = StringArgumentType.getString(it, "hexcolor")
                                        try {
                                            MChat.style =
                                                Style.EMPTY.withColor(TextColor.parseColor(text).result().get())
                                        } catch (e: Exception) {
                                            it.source.sendFailure(
                                                Component
                                                    .literal("失败, 无法解析的颜色值")
                                                    .withStyle(ChatFormatting.RED)
                                            )
                                            return@executes 0
                                        }
                                        val style: MutableComponent = Component
                                            .literal("更新消息颜色成功: $text")
                                            .withStyle(ChatFormatting.WHITE)
                                        it.source.sendSuccess({ style }, true)
                                        return@executes 1
                                    }
                            )
                    )
            )
        }
    }
}