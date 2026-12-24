package com.rumin.apocrypha.toolbox.functions;


import com.rumin.apocrypha.Apocrypha;
import net.minecraft.core.Holder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)//明确把这个类登记在事件总线
public final class TimeController {

    private static int acceleratePriority = 0;
    private static boolean pauseActiveState = false;

    private static long accelerateTarget = 0L;
    private static float pauseDuration = 0F;

    private TimeController() {
    }

    //加速器
    public static void accelerate(MinecraftServer server, long targetTime, float speed, int priority) {
        if (priority <= acceleratePriority) return;
        accelerateTarget = targetTime;
        acceleratePriority = priority;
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
    @SubscribeEvent//引导事件总线监听器在哪
    public static void AccelerateStopJudgement(ServerTickEvent.Post event) {
        if (acceleratePriority == 0) return;

        MinecraftServer server = event.getServer();
        Holder<WorldClock> clock = server.registryAccess().getOrThrow(WorldClocks.OVERWORLD);

        if (server.clockManager().getInstance(clock).totalTicks() >= accelerateTarget) {
            server.clockManager().setTotalTicks(clock, accelerateTarget);
            server.clockManager().setRate(clock, 1.0F);
            acceleratePriority = 0;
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

    //服务器停止时清空全部状态
    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent event) {
        MinecraftServer server = event.getServer();
        Holder<WorldClock> clock = server.registryAccess().getOrThrow(WorldClocks.OVERWORLD);

        //先把时钟恢复正常，免得加速中途退出被写进存档
        server.clockManager().setRate(clock, 1.0F);
        server.tickRateManager().setFrozen(false);

        //再清内存里的状态
        acceleratePriority = 0;
        accelerateTarget = 0L;
        pauseActiveState = false;
        pauseDuration = 0F;
    }
}
