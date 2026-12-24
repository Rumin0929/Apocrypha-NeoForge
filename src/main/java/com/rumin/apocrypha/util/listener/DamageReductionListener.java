package com.rumin.apocrypha.util.listener;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.effect.GhostEffect;
import com.rumin.apocrypha.effect.relic.WaferEffect;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class DamageReductionListener {

    @SubscribeEvent
    public static void onDamage(LivingIncomingDamageEvent event){
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        WaferEffect.damageHandler(event);
        if (event.isCanceled())return;
    }
}
