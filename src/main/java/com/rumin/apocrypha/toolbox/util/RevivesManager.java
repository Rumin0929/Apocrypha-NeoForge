package com.rumin.apocrypha.toolbox.util;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.attachment.ModAttachments;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class RevivesManager {

    @SubscribeEvent
    public static void consumeRevives(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        if (serverPlayer.isCreative())return;

        //        已使用的复活（死亡？）次数+1
        int revives = serverPlayer.getData(ModAttachments.REVIVES);
        serverPlayer.setData(ModAttachments.REVIVES, revives + 1);
    }

    @SubscribeEvent
    public static void remindRevives(PlayerEvent.PlayerRespawnEvent event) {
        ServerPlayer serverPlayer = event.getEntity();
        if (serverPlayer.isCreative())return;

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
                Component.literal("又一次重生，你还剩" + (revivesLimit - revives) + "次复活机会")
                        .withStyle(chatFormatting));
    }

    public static boolean isRevivesExceedLimit(ServerPlayer serverPlayer) {
        int revives = serverPlayer.getData(ModAttachments.REVIVES);
        Difficulty difficulty = serverPlayer.level().getServer().getWorldData().getDifficulty();
        int revivesLimit;
        switch (difficulty) {
            case EASY:
                revivesLimit = 7;
                break;
            case NORMAL:
                revivesLimit = 5;
                break;
            case HARD:
                revivesLimit = 3;
                break;
            default:
                return false;
        }
        return revives > revivesLimit;
    }

    public static void getExtraRevives(ServerPlayer serverPlayer, int reviveCounts) {
        int revives = serverPlayer.getData(ModAttachments.REVIVES);
        serverPlayer.setData(ModAttachments.REVIVES, revives - reviveCounts);
    }
}
