package com.rumin.apocrypha.world.effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class DivineRetributionEffect extends MobEffect {
    public static final int DAMAGE_INTERVAL = 40;

    public DivineRetributionEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        int interval = 40 >> amplification;
        return interval <= 0 || tickCount % interval == 0;
    }

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity owner, int amplification) {
        owner.hurtServer(serverLevel, serverLevel.damageSources().magic(), 1.0F);
        owner.damageCooldownTime = 0;
        return true;
    }
}
