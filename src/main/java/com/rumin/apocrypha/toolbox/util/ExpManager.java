package com.rumin.apocrypha.toolbox.util;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public final class ExpManager {

    public static int getCurrentExperiencePoints(Player player) {
        int perLevel = player.getXpNeededForNextLevel();
        return player.experienceLevel * perLevel + Math.round(player.experienceProgress * perLevel);
    }

    public static boolean canPayExperience(Player player, int experienceNeedToPay) {
        if (player.isCreative()) return true;
        int currentExperience = getCurrentExperiencePoints(player);
        return currentExperience >= experienceNeedToPay;
    }

    public static void handleExperienceCost(ServerPlayer serverPlayer, int experienceCost) {
        if (serverPlayer.isCreative()) return;
        if (getCurrentExperiencePoints(serverPlayer) < experienceCost) {
            experienceCost = getCurrentExperiencePoints(serverPlayer);
        }
        serverPlayer.giveExperiencePoints(-experienceCost);
    }
}
