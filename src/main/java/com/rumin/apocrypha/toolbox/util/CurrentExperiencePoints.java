package com.rumin.apocrypha.toolbox.util;

import net.minecraft.world.entity.player.Player;

public class CurrentExperiencePoints {

    public static int get(Player player) {
        int perLevel = player.getXpNeededForNextLevel();
        return player.experienceLevel * perLevel + Math.round(player.experienceProgress * perLevel);
    }
}
