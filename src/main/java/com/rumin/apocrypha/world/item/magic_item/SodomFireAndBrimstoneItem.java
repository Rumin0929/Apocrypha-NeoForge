package com.rumin.apocrypha.world.item.magic_item;

import com.rumin.apocrypha.sounds.ModSoundEvents;
import com.rumin.apocrypha.toolbox.util.ExpManager;
import com.rumin.apocrypha.toolbox.functions.RainFireAndBrimstone;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;

import java.util.List;

public class SodomFireAndBrimstoneItem extends Item {
    public SodomFireAndBrimstoneItem(Properties properties) {
        super(properties);
    }

    private static final int CHARGE_TICK = 30;
    private static final int EXPERIENCE_COST = 16;

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!ExpManager.canPayExperience(player, EXPERIENCE_COST)) {
            return InteractionResult.FAIL;
        }
        player.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity user) {
        return CHARGE_TICK;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.BOW;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity user) {
        if (!(user instanceof ServerPlayer serverPlayer)) return stack;
        if (level.isClientSide()) return stack;
        if (!ExpManager.canPayExperience(serverPlayer, EXPERIENCE_COST)) return stack;

        level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), ModSoundEvents.FIRE_AND_BRIMSTONE, SoundSource.PLAYERS, 1.0F, 1.0F);
        ServerLevel serverLevel = (ServerLevel) level;
        RainFireAndBrimstone rainFireAndBrimstone = RainFireAndBrimstone.SODOM_FIRE_AND_BRIMSTONE;
        List<BlockPos> blockPosList = rainFireAndBrimstone.selectTarget(serverLevel, serverPlayer);
        for (BlockPos blockPos : blockPosList) {
            rainFireAndBrimstone.destroyTarget(blockPos, serverLevel, serverPlayer);
        }

        ExpManager.handleMagicWeaponExpCost(serverPlayer, EXPERIENCE_COST);
        return stack;
    }
}
