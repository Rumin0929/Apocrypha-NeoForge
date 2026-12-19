package com.rumin.apocrypha.effect;

import com.rumin.apocrypha.sounds.ModSoundEvents;
import com.rumin.apocrypha.tag.ModDamageTypeTags;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

public class DivineAegisEffect extends MobEffect {
    public DivineAegisEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    public static void damageHandler(LivingIncomingDamageEvent event){
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer))return;
        if (!serverPlayer.hasEffect(ApocryphaMobEffects.DIVINE_AEGIS))return;
        if (event.getSource().is(ModDamageTypeTags.HOSTILE_DAMAGE)){
            event.setCanceled(true);
            serverPlayer.addEffect(
                    new MobEffectInstance(ApocryphaMobEffects.INVULNERABILITY,20,0));
            serverPlayer.removeEffect(ApocryphaMobEffects.DIVINE_AEGIS);
            Level level=serverPlayer.level();
            level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), ModSoundEvents.SHIELD_BROKE, SoundSource.PLAYERS, 1.0F, 1.0F);
        }
    }
}
