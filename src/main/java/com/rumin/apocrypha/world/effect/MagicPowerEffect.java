package com.rumin.apocrypha.world.effect;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.tags.ModDamageTypeTags;
import com.rumin.apocrypha.toolbox.util.ExpManager;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerXpEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class MagicPowerEffect extends MobEffect {
    public MagicPowerEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @SubscribeEvent
    public static void onMagicDamage(LivingIncomingDamageEvent event) {
        if (!(event.getSource().getEntity() instanceof LivingEntity livingEntity)) return;
        if (!livingEntity.hasEffect(ApocryphaMobEffects.MAGIC_POWER)) return;
        if (!event.getSource().is(ModDamageTypeTags.IS_MAGIC)) return;
        float damageBaseValue = event.getAmount();
        event.setAmount(damageBaseValue * 1.2F);
    }

    @SubscribeEvent
    public static void onXpChange(PlayerXpEvent.XpChange event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        if (!serverPlayer.hasEffect(ApocryphaMobEffects.MAGIC_POWER)) return;
        if (event.getAmount() >= 0) return;
        int experiencePointsNeed = Math.round(event.getAmount() * 1.2F);
        if (ExpManager.getCurrentExperiencePoints(serverPlayer) < experiencePointsNeed) {
            experiencePointsNeed = ExpManager.getCurrentExperiencePoints(serverPlayer);
        }
        event.setAmount(experiencePointsNeed);
    }
}

