package com.rumin.apocrypha.toolbox.util;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.tags.ModEffectTags;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class IrremovableEffect {

    private static final Set<UUID> BYPASS = new HashSet<>();

    public static void remove(LivingEntity entity, Holder<MobEffect> effect) {
        BYPASS.add(entity.getUUID());
        try {
            entity.removeEffect(effect);
        } finally {
            BYPASS.remove(entity.getUUID());
        }
    }

    public static void removeAll(LivingEntity entity) {
        BYPASS.add(entity.getUUID());
        try {
            entity.removeAllEffects();
        } finally {
            BYPASS.remove(entity.getUUID());
        }
    }

    @SubscribeEvent
    public static void keepEffect(MobEffectEvent.Remove event) {
        if (BYPASS.contains(event.getEntity().getUUID())) return;
        if (event.getEffect().is(ModEffectTags.IRREMOVABLE)) {
            event.setCanceled(true);
        }
    }
}
