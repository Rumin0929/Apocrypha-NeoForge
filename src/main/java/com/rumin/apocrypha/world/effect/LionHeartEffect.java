package com.rumin.apocrypha.world.effect;

import com.rumin.apocrypha.sounds.ModSoundEvents;
import com.rumin.apocrypha.toolbox.functions.SonicAttack;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

import java.util.List;

public class LionHeartEffect extends MobEffect {
    private static final float ROAR_CHANCE = 0.3F;
    private static final float ROAR_DAMAGE = 6;

    public LionHeartEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public void onMobHurt(ServerLevel serverLevel, LivingEntity owner, int amplifier, DamageSource source, float damage) {
        if (damage <= 0) return;
        if (owner.getRandom().nextFloat()>ROAR_CHANCE)return;

        List<LivingEntity> livingEntityList = serverLevel.getEntitiesOfClass(
                LivingEntity.class,
                owner.getBoundingBox().inflate(5),
                e -> e != owner
        );

        SonicAttack sonicAttack = new SonicAttack();

        for (LivingEntity livingEntity : livingEntityList) {
            if (livingEntity.hasEffect(ApocryphaMobEffects.LION_HEART)) continue;
            sonicAttack.sonicWaveHurt(serverLevel, owner, livingEntity, ROAR_DAMAGE);
            sonicAttack.push(owner, livingEntity, 0.5, 1);
            livingEntity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1));
            livingEntity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 0));
        }

        serverLevel.playSound(null, owner.getX(), owner.getY(), owner.getZ(),
                ModSoundEvents.LION_ROAR, SoundSource.PLAYERS, 1.0F, 1.0F);
        serverLevel.sendParticles(ParticleTypes.POOF,
                owner.getX(), owner.getY() + 0.5, owner.getZ(),
                30, 1.5, 0.3, 1.5, 0.03);
    }
}
