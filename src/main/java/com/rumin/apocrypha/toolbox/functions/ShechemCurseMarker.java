package com.rumin.apocrypha.toolbox.functions;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.attachment.ModAttachments;
import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class ShechemCurseMarker {

    @SubscribeEvent
    public static void removeAttachment(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof LivingEntity livingEntity)) return;
        if (livingEntity.level().isClientSide()) return;
        if (!livingEntity.hasData(ModAttachments.SHECHEM_CURSED)) return;
        if (hasShechemCurseEffect(livingEntity)) return;
        livingEntity.setData(ModAttachments.SHECHEM_CURSED, false);

    }

    private static boolean hasShechemCurseEffect(LivingEntity livingEntity) {
        for (MobEffectInstance instance : livingEntity.getActiveEffects()) {
            if (instance.getEffect().value() == ApocryphaMobEffects.SHECHEM_CURSE.value()) {
                return true;
            }
        }
        return false;
    }
}
