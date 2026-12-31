package com.rumin.apocrypha.toolbox.functions;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.attachment.ModAttachments;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class DoomCurse {
    private static final int[] WARNING_HURT_TICKS = {10, 40, 70, 90, 110, 120, 130, 135};

    //做标记以及是否成功打上标记
    public static boolean trySetDoomData(Player player, long doomTime) {
        if (player.getData(ModAttachments.DOOM_TIME) > 0) return false;
        player.setData(ModAttachments.DOOM_TIME, doomTime);
        return true;
    }

    @SubscribeEvent
    public static void executeDoom(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        MinecraftServer server = serverPlayer.level().getServer();
        Holder<WorldClock> clock = server.registryAccess().getOrThrow(WorldClocks.OVERWORLD);
        long currentTime = server.clockManager().getInstance(clock).totalTicks();

        long doomTime = serverPlayer.getData(ModAttachments.DOOM_TIME);
        if (doomTime <= 0 || currentTime < doomTime) return;
        Holder<DamageType> type = serverPlayer.level().registryAccess()
                .lookupOrThrow(Registries.DAMAGE_TYPE)
                .getOrThrow(ResourceKey.create(
                        Registries.DAMAGE_TYPE,
                        Identifier.fromNamespaceAndPath("apocrypha", "destined_death")));

        for (int j : WARNING_HURT_TICKS) {
            if (currentTime == doomTime + j) {
                serverPlayer.hurtServer(serverPlayer.level(), new DamageSource(type), 1.0F);
            }
        }

        if (currentTime >= doomTime + 140) {
            serverPlayer.setData(ModAttachments.DOOM_TIME, 0L);
            serverPlayer.setData(ModAttachments.TELEPORT_INVULNERABILITY, false);
            serverPlayer.hurtServer(serverPlayer.level(), new DamageSource(type), Float.MAX_VALUE);
        }
    }
}