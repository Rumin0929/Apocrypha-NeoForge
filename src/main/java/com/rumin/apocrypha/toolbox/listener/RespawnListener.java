package com.rumin.apocrypha.toolbox.listener;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.attachment.ModAttachments;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class RespawnListener {

    @SubscribeEvent
    public static void remindRevives(PlayerEvent.PlayerRespawnEvent event) {
        ServerPlayer serverPlayer = event.getEntity();
        Difficulty difficulty = serverPlayer.level().getServer().getWorldData().getDifficulty();
        int revives = serverPlayer.getData(ModAttachments.REVIVES);
        int revivesLimit;
        ChatFormatting chatFormatting;
        switch (difficulty) {
            case EASY:
                revivesLimit = 7;
                chatFormatting = ChatFormatting.GOLD;
                break;
            case NORMAL:
                revivesLimit = 5;
                chatFormatting = ChatFormatting.DARK_PURPLE;
                break;
            case HARD:
                revivesLimit = 3;
                chatFormatting = ChatFormatting.DARK_RED;
                break;
            default:
                return;
        }
        serverPlayer.sendSystemMessage(
                Component.literal("已经使用了" + revives + "次复活机会,还剩" + (revivesLimit - revives) + "次")
                        .withStyle(chatFormatting));
    }
}
