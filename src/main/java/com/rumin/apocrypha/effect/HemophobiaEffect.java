package com.rumin.apocrypha.effect;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.tag.ModDamageTypeTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class HemophobiaEffect extends MobEffect {
    public HemophobiaEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @SubscribeEvent
    public static void noMeleeAttack(LivingIncomingDamageEvent event) {
        if (!(event.getSource().getEntity() instanceof LivingEntity livingEntity)) return;
        if (!livingEntity.hasEffect(ApocryphaMobEffects.HEMOPHOBIA)) return;
        if (!event.getSource().is(ModDamageTypeTags.MELEE_ATTACK_DAMAGE)) return;
        event.setCanceled(true);
    }
}
