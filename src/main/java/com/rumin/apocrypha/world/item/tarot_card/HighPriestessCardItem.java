package com.rumin.apocrypha.world.item.tarot_card;

import com.rumin.apocrypha.toolbox.functions.ContainerLoot;
import com.rumin.apocrypha.toolbox.functions.LookedAtContainer;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class HighPriestessCardItem extends Item {
    public HighPriestessCardItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        InteractionResult result = super.use(level, player, hand);

        if (!level.isClientSide()) {
            if ((player instanceof ServerPlayer serverPlayer)) {
                RandomizableContainer targetContainer = LookedAtContainer.findContainer(serverPlayer);
                SimpleContainer temporaryContainer = ContainerLoot.previewLoot(serverPlayer, targetContainer);
                if (temporaryContainer == null) {
                    serverPlayer.sendSystemMessage(Component.literal("这个箱子已经开过了").withStyle(ChatFormatting.GRAY));
                } else {
                    ContainerLoot.sendLoot(serverPlayer, temporaryContainer);
                }

            }
        }

        return result;
    }
}
