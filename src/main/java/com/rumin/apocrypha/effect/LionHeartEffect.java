package com.rumin.apocrypha.effect;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.sounds.ModSoundEvents;
import com.rumin.apocrypha.util.functions.SonicAttack;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

import java.util.List;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class LionHeartEffect extends MobEffect {
    private static final float ROAR_CHANCE = 0.3F;
    private static final float ROAR_DAMAGE = 6;

    public LionHeartEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @SubscribeEvent
    public static void onDamage(LivingDamageEvent.Post event) {
        if (event.getHealthDamage() <= 0) return;
        LivingEntity livingEntity = event.getEntity();
        if (!livingEntity.hasEffect(ApocryphaMobEffects.LION_HEART)) return;
        if (livingEntity.getRandom().nextFloat() > ROAR_CHANCE) return;
        if (!(livingEntity.level() instanceof ServerLevel serverLevel)) return;

        List<Mob> mobs = serverLevel.getEntitiesOfClass(
                Mob.class, livingEntity.getBoundingBox().inflate(5)
        );

        SonicAttack sonicAttack = new SonicAttack();

        for (Mob mob : mobs) {
            if (mob.hasEffect(ApocryphaMobEffects.LION_HEART)) continue;
            sonicAttack.sonicWaveHurt(serverLevel, livingEntity, mob, ROAR_DAMAGE);
            sonicAttack.push(livingEntity, mob, 0.5, 1);
            mob.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1));
            mob.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 0));
        }

        serverLevel.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(),
                ModSoundEvents.LION_ROAR, SoundSource.PLAYERS, 1.0F, 1.0F);
        serverLevel.sendParticles(ParticleTypes.POOF,
                livingEntity.getX(), livingEntity.getY() + 0.5, livingEntity.getZ(),
                30, 1.5, 0.3, 1.5, 0.03);
    }
}
