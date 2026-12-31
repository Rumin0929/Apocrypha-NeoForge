package com.rumin.apocrypha.world.item;

import com.rumin.apocrypha.attachment.ModAttachments;
import com.rumin.apocrypha.toolbox.util.ExtraReviveAnimationId;
import com.rumin.apocrypha.toolbox.util.RevivesManager;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SpirteItem extends Item {
    private static final double PRIZE_CHANCE_EASY = 0.05;
    private static final double PRIZE_CHANCE_NORMAL = 0.04;
    private static final double PRIZE_CHANCE_HARD = 0.03;
    private static final double FOOD_POISONING_CHANCE = 0.08;

    public SpirteItem(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack itemStack, Level level, LivingEntity entity) {

        if (!level.isClientSide()) {
            if (entity instanceof ServerPlayer serverPlayer) {
                Difficulty difficulty = level.getDifficulty();
                double prizeChance;
                switch (difficulty) {
                    case EASY:
                        prizeChance = PRIZE_CHANCE_EASY;
                        break;
                    case NORMAL:
                        prizeChance = PRIZE_CHANCE_NORMAL;
                        break;
                    case HARD:
                        prizeChance = PRIZE_CHANCE_HARD;
                        break;
                    default:
                        return super.finishUsingItem(itemStack, level, entity);
                }
                if (serverPlayer.getRandom().nextFloat() < prizeChance) {
                    RevivesManager.getExtraRevives(serverPlayer, 1);

                    serverPlayer.setData(ModAttachments.EXTRA_REVIVE_ANIMATION_ID, ExtraReviveAnimationId.SPIRTE);
                    level.broadcastEntityEvent(serverPlayer, (byte) 35);
                    serverPlayer.setData(ModAttachments.EXTRA_REVIVE_ANIMATION_ID, 0);

                    serverPlayer.sendOverlayMessage(
                            Component.translatable("message.apocrypha.spirte.extra_revive")
                                    .withStyle(ChatFormatting.GREEN));
                }
                if (serverPlayer.getRandom().nextFloat() < FOOD_POISONING_CHANCE) {
                    serverPlayer.addEffect(new MobEffectInstance(MobEffects.POISON, 400, 0));
                    serverPlayer.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 400, 0));
                }
            }
        }

        return super.finishUsingItem(itemStack, level, entity);
    }

}
