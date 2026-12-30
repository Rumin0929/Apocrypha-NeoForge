package com.rumin.apocrypha.toolbox.listener;

import com.mojang.logging.LogUtils;
import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.toolbox.functions.DoomCurse;
import com.rumin.apocrypha.toolbox.functions.FriendlyMonster;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import org.slf4j.Logger;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class DeathListener {

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        DoomCurse.deathHandler(event);
        FriendlyMonster.deathClearTag(serverPlayer);
    }
}