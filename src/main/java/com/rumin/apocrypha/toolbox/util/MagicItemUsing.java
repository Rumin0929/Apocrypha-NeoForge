package com.rumin.apocrypha.toolbox.util;

import com.rumin.apocrypha.world.attribute.ModAttributes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public final class MagicItemUsing {
    private final int magicConduction;
    private final int magicStorage;
    private final int magicPower;

    private final double baseExperienceCost;
    private final double baseDamage;

    private final Player player;

    public MagicItemUsing(int magicConduction, int magicStorage, Player player, double baseExperienceCost, double baseDamage) {
        this.magicConduction = magicConduction;
        this.magicStorage = magicStorage;

        this.baseExperienceCost = baseExperienceCost;
        this.baseDamage = baseDamage;

        this.player = player;
        this.magicPower = (int) player.getAttributeValue(ModAttributes.MAGIC_POWER);
    }


    public boolean canPayExperience() {
        return ExpManager.canPayExperience(player, getFinalExperienceCost());
    }

    public void costExperience() {
        if (!(player instanceof ServerPlayer serverPlayer)) return;
        int finalExperienceCost = getFinalExperienceCost();
        ExpManager.handleExperienceCost(serverPlayer, finalExperienceCost);
    }

    public float getFinalDamage() {
        int actualMultiplier = getActualMultiplier();
        int damageBonus = getDamageBonus(actualMultiplier);
        double finalDamage = (baseDamage + damageBonus) * (1 + (double) actualMultiplier / 10000);
        return (float) finalDamage;
    }

    private int getActualMultiplier() {
        return Math.min(magicPower * magicConduction, magicStorage * 100);
    }

    private int getDamageBonus(int actualMultiplier) {
        return actualMultiplier / 5000;
    }

    private int getFinalExperienceCost() {
        double actualMultiplier = (double) getActualMultiplier() / 10000;
        return (int) Math.round(baseExperienceCost * ((1 + actualMultiplier)) / Math.sqrt((double) magicConduction / 100));
    }

}
