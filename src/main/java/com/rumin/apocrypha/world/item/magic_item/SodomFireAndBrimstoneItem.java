package com.rumin.apocrypha.world.item.magic_item;

import com.rumin.apocrypha.sounds.ModSoundEvents;
import com.rumin.apocrypha.toolbox.functions.RainFireAndBrimstone;
import com.rumin.apocrypha.toolbox.util.MagicItemUsing;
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

    private static final int MAGIC_CONDUCTION = 40;
    private static final int MAGIC_STORAGE = 300;

    private static final double BASE_EXPERIENCE_COST = 12.02; //常态约19
    private static final double BASE_DAMAGE = 11;

    private static final int CHARGE_TICK = 30;

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        MagicItemUsing magicItemUsing = new MagicItemUsing(MAGIC_CONDUCTION, MAGIC_STORAGE, player, BASE_EXPERIENCE_COST, BASE_DAMAGE);
        if (!magicItemUsing.canPayExperience()) {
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
        MagicItemUsing magicItemUsing = new MagicItemUsing(MAGIC_CONDUCTION, MAGIC_STORAGE, serverPlayer, BASE_EXPERIENCE_COST, BASE_DAMAGE);
        if (!magicItemUsing.canPayExperience()) return stack;

        level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), ModSoundEvents.FIRE_AND_BRIMSTONE, SoundSource.PLAYERS, 1.0F, 1.0F);
        ServerLevel serverLevel = (ServerLevel) level;

        RainFireAndBrimstone sodomFireAndBrimstone = RainFireAndBrimstone.SODOM_FIRE_AND_BRIMSTONE;
        float finalDamage = magicItemUsing.getFinalDamage();

        List<BlockPos> blockPosList = sodomFireAndBrimstone.selectTarget(serverLevel, serverPlayer);
        for (BlockPos blockPos : blockPosList) {
            sodomFireAndBrimstone.destroyTarget(blockPos, serverLevel, serverPlayer, finalDamage);
        }

        magicItemUsing.costExperience();
        return stack;
    }
}
