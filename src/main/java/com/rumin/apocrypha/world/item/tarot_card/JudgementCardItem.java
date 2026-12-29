package com.rumin.apocrypha.world.item.tarot_card;

import com.rumin.apocrypha.sounds.ModSoundEvents;
import com.rumin.apocrypha.toolbox.functions.RainFireAndBrimstone;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

import java.util.List;

public class JudgementCardItem extends Item {
    private static final float DAMAGE = 60;

    public JudgementCardItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        InteractionResult result = super.use(level, player, hand);

        if (!level.isClientSide()) {
            ServerLevel serverLevel = (ServerLevel) level;
            RainFireAndBrimstone judgementCard = RainFireAndBrimstone.JUDGEMENT_CARD;
            List<BlockPos> blockPosList = judgementCard.selectTarget(serverLevel, player);
            for (BlockPos blockPos : blockPosList) {
                judgementCard.destroyTarget(blockPos, serverLevel, player, DAMAGE);
            }
            level.playSound(null, player.getX(), player.getY(), player.getZ(), ModSoundEvents.FIRE_AND_BRIMSTONE, SoundSource.PLAYERS, 1.0F, 1.0F);
        }

        return result;
    }
}
