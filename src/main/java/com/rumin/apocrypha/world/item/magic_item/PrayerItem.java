package com.rumin.apocrypha.world.item.magic_item;

import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import com.rumin.apocrypha.tags.ModEntityTypeTags;
import com.rumin.apocrypha.toolbox.util.ExpManager;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;

public class PrayerItem extends Item {
    public PrayerItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        player.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity user) {
        return 72000;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.BOW;
    }

    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity entity, int remainingTicks) {
        if (!(entity instanceof ServerPlayer serverPlayer)) return false;
        if (level.isClientSide()) return false;

        int heldTicks = getUseDuration(stack, serverPlayer) - remainingTicks;
        int experienceNeed = heldTicks / 3;
        if (!ExpManager.canPayExperience(serverPlayer, experienceNeed)) {
            experienceNeed = ExpManager.getCurrentExperiencePoints(serverPlayer);
            heldTicks = experienceNeed * 3;
        }

        for (Mob mob : level.getEntitiesOfClass(
                Mob.class, serverPlayer.getBoundingBox().inflate(8)
        )) {
            mob.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, heldTicks, 3));
            mob.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, heldTicks * 2, 1));
            if (mob.is(EntityTypeTags.UNDEAD) || mob.is(ModEntityTypeTags.VAMPIRE)) {
                mob.removeEffect(ApocryphaMobEffects.BLOODLUST);
                mob.addEffect(new MobEffectInstance(ApocryphaMobEffects.DIVINE_RETRIBUTION, heldTicks, 2));
            }
        }
        level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 1.0F, 1.0F);

        ExpManager.handleMagicWeaponExpCost(serverPlayer, experienceNeed);
        return true;
    }
}
