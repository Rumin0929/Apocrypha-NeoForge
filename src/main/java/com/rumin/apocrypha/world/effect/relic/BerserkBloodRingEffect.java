package com.rumin.apocrypha.world.effect.relic;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class BerserkBloodRingEffect extends MobEffect {
    public BerserkBloodRingEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @SubscribeEvent
    public static void bloodSuck(LivingDamageEvent.Post event) {
        if (event.getHealthDamage() <= 0) return;
        if (!(event.getSource().getEntity() instanceof LivingEntity livingEntity)) return;
        if (!livingEntity.hasEffect(ApocryphaMobEffects.BERSERK_BLOOD_RING)) return;

        float healAmount;
        if (livingEntity.hasEffect(ApocryphaMobEffects.BLOODLUST)) {
            healAmount = (float) (event.getHealthDamage() * 0.2);
        } else {
            healAmount = (float) (event.getHealthDamage() * 0.1);
        }

        livingEntity.heal(healAmount);
        if (!livingEntity.hasEffect(ApocryphaMobEffects.BLOODLUST)) {
            livingEntity.level().playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), SoundEvents.WITHER_AMBIENT, SoundSource.PLAYERS, 0.5F, 0.5F);
        }
        livingEntity.addEffect(new MobEffectInstance(ApocryphaMobEffects.BLOODLUST, 60, 0));
    }
}
