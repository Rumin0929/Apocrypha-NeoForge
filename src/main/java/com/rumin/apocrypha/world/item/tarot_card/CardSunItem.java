package com.rumin.apocrypha.world.item.tarot_card;

import com.rumin.apocrypha.attachment.ModAttachments;
import com.rumin.apocrypha.toolbox.functions.TimeController;
import net.minecraft.core.Holder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class CardSunItem extends Item {
    private static final int PRIORITY = 8;

    public CardSunItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        InteractionResult result = super.use(level, player, hand);

        if (level instanceof ServerLevel serverLevel) {
            if (serverLevel.getData(ModAttachments.ACCELERATE_PRIORITY) >= PRIORITY) return result;

            MinecraftServer server = level.getServer();
            Holder<WorldClock> clock = server.registryAccess().getOrThrow(WorldClocks.OVERWORLD);
            long currentTime = server.clockManager().getInstance(clock).totalTicks();
            long currentDayTime = currentTime % 24000;
            if (currentDayTime >= 11834 && currentDayTime < 22200) {
                server.clockManager().setTotalTicks(clock, currentTime - currentDayTime + 30000);
            } else if (currentDayTime < 11834) {
                TimeController.accelerate(serverLevel, currentTime - currentDayTime + 11834, 0.2F, PRIORITY);
            } else {
                TimeController.accelerate(serverLevel, currentTime - currentDayTime + 35834, 0.2F, PRIORITY);
            }
            server.setWeatherParameters(0, 0, false, false);

            serverLevel.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.AMBIENT_CAVE, SoundSource.PLAYERS, 1.0F, 1.0F);
        }

        return result;
    }
}
