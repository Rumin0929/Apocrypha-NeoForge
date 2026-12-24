package com.rumin.apocrypha.toolbox.functions;


import com.mojang.logging.LogUtils;
import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.attachment.ModAttachments;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import org.slf4j.Logger;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public final class TimeController {
    public static final Logger LOGGER = LogUtils.getLogger();

    private static boolean pauseActiveState = false;
    private static float pauseDuration = 0F;

    private TimeController() {
    }

    //加速器
    public static void accelerate(ServerLevel serverLevel, long targetTime, float speed, int priority) {
        int acceleratePriority = 0;
        if (serverLevel.hasData(ModAttachments.ACCELERATE_PRIORITY)) {
            acceleratePriority = serverLevel.getData(ModAttachments.ACCELERATE_PRIORITY);
        }
        if (priority <= acceleratePriority) return;

        serverLevel.setData(ModAttachments.ACCELERATE_PRIORITY, priority);
        serverLevel.setData(ModAttachments.ACCELERATE_TARGET, targetTime);

        MinecraftServer server = serverLevel.getServer();
        server.clockManager().setRate(
                server.registryAccess().getOrThrow(WorldClocks.OVERWORLD), speed);
    }

    //暂停器
    public static void pause(MinecraftServer server, float Duration) {
        if (pauseActiveState) return;
        pauseDuration = Duration * 20;
        server.tickRateManager().setFrozen(true);
        pauseActiveState = true;
    }

    //加速计时器
    @SubscribeEvent
    public static void AccelerateStopJudgement(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel serverLevel)) return;
        if (!serverLevel.hasData(ModAttachments.ACCELERATE_PRIORITY)) return;

        if (serverLevel.getData(ModAttachments.ACCELERATE_PRIORITY) == 0) return;

        LOGGER.info("优先级{}",serverLevel.getData(ModAttachments.ACCELERATE_PRIORITY));

        long accelerateTarget = serverLevel.getData(ModAttachments.ACCELERATE_TARGET);
        MinecraftServer server = serverLevel.getServer();
        Holder<WorldClock> clock = server.registryAccess().getOrThrow(WorldClocks.OVERWORLD);

        if (server.clockManager().getInstance(clock).totalTicks() >= accelerateTarget) {
            server.clockManager().setTotalTicks(clock, accelerateTarget);
            server.clockManager().setRate(clock, 1.0F);

            serverLevel.setData(ModAttachments.ACCELERATE_PRIORITY, 0);
            serverLevel.setData(ModAttachments.ACCELERATE_TARGET, 0L);
        }
    }

    //暂停计时器
    @SubscribeEvent
    public static void PauseStopJudgement(ServerTickEvent.Post event) {
        if (!pauseActiveState) return;

        if (pauseDuration > 0) {
            pauseDuration--;
        } else {
            MinecraftServer server = event.getServer();
            server.tickRateManager().setFrozen(false);
            pauseActiveState = false;
        }
    }

    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent event) {
        MinecraftServer server = event.getServer();

        pauseActiveState = false;
        pauseDuration = 0F;
    }
}
