package com.rumin.apocrypha.world.effect.relic;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class HolyGrailEffect extends MobEffect {
    public HolyGrailEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return true;
    }

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
        if (!(mob instanceof ServerPlayer serverPlayer)) return false;
        if (serverPlayer.tickCount % 40 == 0) {
            serverPlayer.giveExperiencePoints(2);
        }
        return true;
    }
}
