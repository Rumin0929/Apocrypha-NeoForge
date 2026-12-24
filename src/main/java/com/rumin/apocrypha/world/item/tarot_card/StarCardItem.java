package com.rumin.apocrypha.world.item.tarot_card;

import com.rumin.apocrypha.toolbox.functions.ContainerLoot;
import com.rumin.apocrypha.toolbox.functions.LookedAtContainer;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class StarCardItem extends Item {
    public StarCardItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        InteractionResult result = super.use(level, player, hand);

        if (!level.isClientSide()) {
            if (player instanceof ServerPlayer serverPlayer) {
                RandomizableContainer targetContainer = LookedAtContainer.findContainer(serverPlayer);
                if (targetContainer == null) {
                    serverPlayer.sendSystemMessage(Component.literal("面前没有宝箱").withStyle(ChatFormatting.GRAY));
                } else {
                    ContainerLoot.rerollLoot(serverPlayer, targetContainer);
                    if (targetContainer.getLootTable() != null) {
                        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.RESPAWN_ANCHOR_SET_SPAWN, SoundSource.PLAYERS, 1.0F, 1.0F);
                    }
                }
            }
        }

        return result;
    }
}
