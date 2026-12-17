package com.rumin.apocrypha.item;

import com.rumin.apocrypha.util.CurrentExperiencePoints;
import com.rumin.apocrypha.util.functions.SonicBoom;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;

import java.util.*;

public class SeveredStringEcho extends Item {
    public SeveredStringEcho(Properties properties) {
        super(properties);
    }

    private static final int EXPERIENCE_COST = 6;
    private static final int PER_ATTACK_TICKS_NEED = 10;
    private static final int MAX_ATTACK_COUNT = 7;
    private static final float DAMAGE = 6;


    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (CurrentExperiencePoints.get(player) < EXPERIENCE_COST) {
            return InteractionResult.FAIL;
        }
        player.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity user) {
        return (MAX_ATTACK_COUNT + 1) * PER_ATTACK_TICKS_NEED;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.BOW;
    }

    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity entity, int remainingTicks) {
        if (!(entity instanceof ServerPlayer serverPlayer)) return false;
        if (!(level instanceof ServerLevel serverLevel)) return false;
        if (CurrentExperiencePoints.get(serverPlayer) < EXPERIENCE_COST) return false;

        int heldTicks = getUseDuration(stack, entity) - remainingTicks;
        int attackCount = heldTicks / PER_ATTACK_TICKS_NEED;
        attackCount = Math.clamp(attackCount, 1, MAX_ATTACK_COUNT);
        if (CurrentExperiencePoints.get(serverPlayer) < attackCount * EXPERIENCE_COST) {
            attackCount = CurrentExperiencePoints.get(serverPlayer) / EXPERIENCE_COST;
        }

        SonicBoom sonicBoom = new SonicBoom();
        Set<UUID> selected = new HashSet<>();
        List<Mob> targetList = new ArrayList<>();

        for (int i = 1; i <= attackCount; i++) {
            Mob target = findNearestMob(serverPlayer, serverLevel, selected);
            if (target == null) continue;
            targetList.add(target);
        }

        if (targetList.isEmpty()) return false;

        for (Mob mob : targetList) {
            sonicBoom.hurt(serverLevel, serverPlayer, mob, DAMAGE);
            serverLevel.sendParticles(ParticleTypes.SCULK_SOUL, mob.getBoundingBox().getCenter().x, mob.getBoundingBox().getCenter().y, mob.getBoundingBox().getCenter().z,
                    4, 0.5, 0.5, 0.5, 0.02);
        }

        attackCount = targetList.size();
        level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), SoundEvents.NOTE_BLOCK_HARP, SoundSource.PLAYERS,
                (0.4F * attackCount), (float) Math.pow(2, (double) (-12 + (3 * attackCount)) / 12));

        serverPlayer.giveExperiencePoints(-EXPERIENCE_COST * attackCount);
        stack.hurtAndBreak(1, serverPlayer, serverPlayer.getUsedItemHand());
        return true;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity user) {
        if (!(user instanceof ServerPlayer serverPlayer)) return stack;
        if (!(level instanceof ServerLevel serverLevel)) return stack;
        if (CurrentExperiencePoints.get(serverPlayer) < EXPERIENCE_COST) return stack;

        int attackCount = MAX_ATTACK_COUNT;
        if (CurrentExperiencePoints.get(serverPlayer) < attackCount * EXPERIENCE_COST) {
            attackCount = CurrentExperiencePoints.get(serverPlayer) / EXPERIENCE_COST;
        }

        SonicBoom sonicBoom = new SonicBoom();
        Set<UUID> selected = new HashSet<>();
        List<Mob> targetList = new ArrayList<>();

        for (int i = 1; i <= attackCount; i++) {
            Mob target = findNearestMob(serverPlayer, serverLevel, selected);
            if (target == null) continue;
            targetList.add(target);
        }

        if (targetList.isEmpty()) return stack;

        for (Mob mob : targetList) {
            sonicBoom.hurt(serverLevel, serverPlayer, mob, DAMAGE);
            serverLevel.sendParticles(ParticleTypes.SCULK_SOUL, mob.getBoundingBox().getCenter().x, mob.getBoundingBox().getCenter().y, mob.getBoundingBox().getCenter().z,
                    4, 0.5, 0.5, 0.5, 0.02);
        }

        attackCount = targetList.size();
        level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), SoundEvents.NOTE_BLOCK_HARP, SoundSource.PLAYERS,
                (0.4F * attackCount), (float) Math.pow(2, (double) (-12 + (3 * attackCount)) / 12));

        serverPlayer.giveExperiencePoints(-EXPERIENCE_COST * attackCount);
        stack.hurtAndBreak(1, serverPlayer, serverPlayer.getUsedItemHand());
        return stack;
    }

    private Mob findNearestMob(ServerPlayer serverPlayer, ServerLevel serverLevel, Set<UUID> selected) {
        List<Mob> mobs = serverLevel.getEntitiesOfClass(Mob.class, serverPlayer.getBoundingBox().inflate(12));

        double nearestDistance = 0;
        Mob target = null;

        for (Mob mob : mobs) {
            if (selected.contains(mob.getUUID())) continue;

            double distance = mob.getBoundingBox().getCenter().subtract(serverPlayer.getBoundingBox().getCenter()).length();
            if (nearestDistance == 0 || distance < nearestDistance) {
                nearestDistance = distance;
                target = mob;
            }
        }

        if (target != null) {
            selected.add(target.getUUID());
        }
        return target;
    }
}
