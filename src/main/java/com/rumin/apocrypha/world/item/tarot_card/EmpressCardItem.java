package com.rumin.apocrypha.world.item.tarot_card;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;

public class EmpressCardItem extends Item {
    public EmpressCardItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        InteractionResult result = super.use(level, player, hand);

        if (!level.isClientSide()) {
            if (player instanceof ServerPlayer serverPlayer) {
                ServerLevel serverLevel = (ServerLevel) serverPlayer.level();
                BlockPos centerPosition = serverPlayer.blockPosition();
                for (BlockPos blockPosition : BlockPos.betweenClosed(
                        centerPosition.offset(-7, -7, -7), centerPosition.offset(7, 7, 7))) {
                    BlockState blockState = serverLevel.getBlockState(blockPosition);
                    if (blockState.getBlock() instanceof CropBlock cropBlock && !cropBlock.isMaxAge(blockState)) {
                        serverLevel.setBlock(blockPosition, cropBlock.getStateForAge(cropBlock.getMaxAge()), Block.UPDATE_ALL);
                    }
                }
            }
        }

        return result;
    }
}
