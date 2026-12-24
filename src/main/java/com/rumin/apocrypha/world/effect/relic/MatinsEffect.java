package com.rumin.apocrypha.world.effect.relic;

import com.mojang.logging.LogUtils;
import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import net.minecraft.core.Holder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerWakeUpEvent;
import org.slf4j.Logger;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class MatinsEffect extends MobEffect {
    private static final long TOLERANCE = 20L;
    public static final Logger LOGGER = LogUtils.getLogger();

    public MatinsEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @SubscribeEvent
    public static void onWakeUp(PlayerWakeUpEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        if (!serverPlayer.hasEffect(ApocryphaMobEffects.MATINS)) return;

        if (event.wakeImmediately()) return;
        MinecraftServer server = serverPlayer.level().getServer();
        Holder<WorldClock> clock = server.registryAccess().getOrThrow(WorldClocks.OVERWORLD);
        long currentDayTicks = server.clockManager().getInstance(clock).totalTicks() % 24000L;
        if (currentDayTicks > TOLERANCE) return;

        serverPlayer.heal(serverPlayer.getMaxHealth());
        serverPlayer.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 120 * 20, 1));
        serverPlayer.addEffect(new MobEffectInstance(ApocryphaMobEffects.DIVINE_AEGIS, -1, 0));
    }
}
