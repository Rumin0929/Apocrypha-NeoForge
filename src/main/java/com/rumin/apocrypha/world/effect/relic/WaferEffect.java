package com.rumin.apocrypha.world.effect.relic;

import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import com.rumin.apocrypha.sounds.ModSoundEvents;
import com.rumin.apocrypha.tags.ModDamageTypeTags;
import com.rumin.apocrypha.toolbox.util.IrremovableEffect;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

public class WaferEffect extends MobEffect {
    public WaferEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    public static void damageHandler(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        if (!(serverPlayer.hasEffect(ApocryphaMobEffects.WAFER))) return;
        event.setAmount(event.getAmount() * 0.5F);

        //与幽灵buff的联动
        if (serverPlayer.hasEffect(ApocryphaMobEffects.GHOST)) {
            if (event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return;
            if (event.getSource().is(ModDamageTypeTags.GHOST_IMMUNE_TO)) return;

            if (serverPlayer.hasEffect(ApocryphaMobEffects.INVULNERABILITY)) return;//无敌buff存在时让位给无敌
            if (event.getSource().is(ModDamageTypeTags.IS_HOSTILE)
                    && serverPlayer.hasEffect(ApocryphaMobEffects.DIVINE_AEGIS)) return;//神圣庇护存在时让位给神圣庇护
            event.setCanceled(true);
            serverPlayer.addEffect(new MobEffectInstance(ApocryphaMobEffects.INVULNERABILITY, 20, 0));
            Level level = serverPlayer.level();
            level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), ModSoundEvents.SHIELD_BROKE, SoundSource.PLAYERS, 1.0F, 1.0F);
            IrremovableEffect.remove(serverPlayer, ApocryphaMobEffects.WAFER);
        }
    }

}
