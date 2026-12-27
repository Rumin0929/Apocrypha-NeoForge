package com.rumin.apocrypha.world.effect;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.sounds.ModSoundEvents;
import com.rumin.apocrypha.tags.ModDamageTypeTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class DivineAegisEffect extends MobEffect {
    public DivineAegisEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @SubscribeEvent
    public static void damageHandler(LivingIncomingDamageEvent event) {
        LivingEntity livingEntity = event.getEntity();
        if (!livingEntity.hasEffect(ApocryphaMobEffects.DIVINE_AEGIS)) return;
        if (livingEntity.hasEffect(ApocryphaMobEffects.INVULNERABILITY)) return;//无敌buff存在时时让位给无敌
        if (event.getSource().is(ModDamageTypeTags.IS_HOSTILE)) {
            event.setCanceled(true);
            livingEntity.addEffect(
                    new MobEffectInstance(ApocryphaMobEffects.INVULNERABILITY, 20, 0));
            livingEntity.removeEffect(ApocryphaMobEffects.DIVINE_AEGIS);
            Level level = livingEntity.level();
            level.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), ModSoundEvents.SHIELD_BROKE, SoundSource.PLAYERS, 1.0F, 1.0F);
        }
    }
}
