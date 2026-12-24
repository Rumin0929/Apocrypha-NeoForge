package com.rumin.apocrypha.world.item.tarot_card;

import com.rumin.apocrypha.toolbox.functions.TimeController;
import net.minecraft.core.Holder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class SunCardItem extends Item {
    private static final int PRIORITY =16;

    public SunCardItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        InteractionResult result = super.use(level, player, hand);

        if (level instanceof ServerLevel serverLevel) {
            MinecraftServer server = serverLevel.getServer();
            Holder<WorldClock> clock = server.registryAccess().getOrThrow(WorldClocks.OVERWORLD);
            long currentTime = server.clockManager().getInstance(clock).totalTicks();
            long currentDay = currentTime / 24000;
            long targetTime = currentDay * 24000 + 22200;
            if (targetTime <= currentTime) targetTime += 24000;
            TimeController.accelerate(serverLevel, targetTime, 120, PRIORITY);


            server.setWeatherParameters(0, 0, false, false);
        }

        return result;
    }
}