package com.rumin.apocrypha.toolbox.listener;

import com.mojang.logging.LogUtils;
import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.attachment.ModAttachments;
import com.rumin.apocrypha.toolbox.functions.DoomCurse;
import com.rumin.apocrypha.toolbox.functions.FriendlyMonster;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import org.slf4j.Logger;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class DeathListener {
    public static final Logger LOGGER = LogUtils.getLogger();

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        DoomCurse.deathHandler(event);
        FriendlyMonster.deathClearTag(serverPlayer);

//        已使用的复活（死亡？）次数+1
        int revives = serverPlayer.getData(ModAttachments.REVIVES);
        serverPlayer.setData(ModAttachments.REVIVES, revives + 1);
    }

    public static boolean isRevivesExceedLimit(ServerPlayer serverPlayer) {
        int revives = serverPlayer.getData(ModAttachments.REVIVES);
        Difficulty difficulty = serverPlayer.level().getServer().getWorldData().getDifficulty();
        int revivesLimit;
        switch (difficulty) {
            case EASY:
                revivesLimit = 7;
                break;
            case NORMAL:
                revivesLimit = 5;
                break;
            case HARD:
                revivesLimit = 3;
                break;
            default:
                return false;
        }
        return revives > revivesLimit;
    }
}