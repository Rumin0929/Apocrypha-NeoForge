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
        LivingEntity eventEntity = event.getEntity();
        if (!eventEntity.hasEffect(ApocryphaMobEffects.LION_HEART)) return;
        if (eventEntity.getRandom().nextFloat() > ROAR_CHANCE) return;
        if (!(eventEntity.level() instanceof ServerLevel serverLevel)) return;

        List<LivingEntity> livingEntityList = serverLevel.getEntitiesOfClass(
                LivingEntity.class,
                eventEntity.getBoundingBox().inflate(5),
                e -> e != eventEntity
        );

        SonicAttack sonicAttack = new SonicAttack();

        for (LivingEntity livingEntity : livingEntityList) {
            if (livingEntity.hasEffect(ApocryphaMobEffects.LION_HEART)) continue;
            sonicAttack.sonicWaveHurt(serverLevel, eventEntity, livingEntity, ROAR_DAMAGE);
            sonicAttack.push(eventEntity, livingEntity, 0.5, 1);
            livingEntity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1));
            livingEntity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 0));
        }

        serverLevel.playSound(null, eventEntity.getX(), eventEntity.getY(), eventEntity.getZ(),
                ModSoundEvents.LION_ROAR, SoundSource.PLAYERS, 1.0F, 1.0F);
        serverLevel.sendParticles(ParticleTypes.POOF,
                eventEntity.getX(), eventEntity.getY() + 0.5, eventEntity.getZ(),
                30, 1.5, 0.3, 1.5, 0.03);
    }
}
