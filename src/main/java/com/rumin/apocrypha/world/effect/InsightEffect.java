package com.rumin.apocrypha.world.effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

public class InsightEffect extends MobEffect {
    public InsightEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return tickCount % 200 == 0;
    }

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity owner, int amplification) {
        if (!(owner instanceof ServerPlayer serverPlayer)) return true;

        for (LivingEntity livingEntity : serverLevel.getEntitiesOfClass(
                LivingEntity.class,
                serverPlayer.getBoundingBox().inflate(80),
                e -> e != owner)) {
            livingEntity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0));
        }

        serverPlayer.removeEffect(MobEffects.DARKNESS);
        serverPlayer.removeEffect(MobEffects.BLINDNESS);

        serverLevel.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 0.6F, 1.0F);

        return true;
    }
}
