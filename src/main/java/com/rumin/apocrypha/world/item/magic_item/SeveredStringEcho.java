package com.rumin.apocrypha.world.item.magic_item;

import com.rumin.apocrypha.toolbox.util.CurrentExperiencePoints;
import com.rumin.apocrypha.toolbox.functions.SonicAttack;
import net.minecraft.core.particles.ParticleTypes;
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
    private static final int MAX_ATTACK_COUNT = 7;
    private static final float DAMAGE_BASE_VALUE = 4;
    private static final int[] PER_ATTACK_TICKS_NEED = {0, 20, 30, 40, 45, 50, 55};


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
        return 60;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.BOW;
    }

    @Override
    public void onUseTick(Level level, LivingEntity livingEntity, ItemStack itemStack, int ticksRemaining) {
        int heldTicks = getUseDuration(itemStack, livingEntity) - ticksRemaining;
        for (int i = 0; i < PER_ATTACK_TICKS_NEED.length; i++) {
            if (heldTicks == PER_ATTACK_TICKS_NEED[i]) {
                level.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), SoundEvents.NOTE_BLOCK_HARP, SoundSource.PLAYERS,
                        (0.4F * i),
                        (float) Math.pow(2, (double) (-12 + (3 * i)) / 12));
            }
        }
    }

    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity entity, int remainingTicks) {
        if (!(entity instanceof ServerPlayer serverPlayer)) return false;
        if (!(level instanceof ServerLevel serverLevel)) return false;
        if (CurrentExperiencePoints.get(serverPlayer) < EXPERIENCE_COST) return false;

        int heldTicks = getUseDuration(stack, entity) - remainingTicks;
        int attackCount = 1;
        float damage = DAMAGE_BASE_VALUE;
        for (int i = 0; i < PER_ATTACK_TICKS_NEED.length; i++) {
            if (heldTicks < PER_ATTACK_TICKS_NEED[i]) continue;
            attackCount = i + 1;
            damage += i;
        }
        attackCount = Math.clamp(attackCount, 1, MAX_ATTACK_COUNT);
        if (CurrentExperiencePoints.get(serverPlayer) < attackCount * EXPERIENCE_COST) {
            attackCount = CurrentExperiencePoints.get(serverPlayer) / EXPERIENCE_COST;
        }

        SonicAttack sonicAttack = new SonicAttack();
        Set<UUID> selected = new HashSet<>();
        List<Mob> targetList = new ArrayList<>();

        for (int i = 1; i <= attackCount; i++) {
            Mob target = findNearestMob(serverPlayer, serverLevel, selected);
            if (target == null) continue;
            targetList.add(target);
        }

        if (targetList.isEmpty()) return false;

        for (Mob mob : targetList) {
            sonicAttack.sonicWaveHurt(serverLevel, serverPlayer, mob, damage);
            serverLevel.sendParticles(ParticleTypes.SCULK_SOUL, mob.getBoundingBox().getCenter().x, mob.getBoundingBox().getCenter().y, mob.getBoundingBox().getCenter().z,
                    4, 0.5, 0.5, 0.5, 0.02);
        }

        attackCount = targetList.size();
        level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), SoundEvents.NOTE_BLOCK_HARP, SoundSource.PLAYERS,
                3.0F, (float) Math.pow(2, (double) (-12 + (3 * attackCount)) / 12));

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

        SonicAttack sonicAttack = new SonicAttack();
        Set<UUID> selected = new HashSet<>();
        List<Mob> targetList = new ArrayList<>();

        for (int i = 1; i <= attackCount; i++) {
            Mob target = findNearestMob(serverPlayer, serverLevel, selected);
            if (target == null) continue;
            targetList.add(target);
        }

        if (targetList.isEmpty()) return stack;

        for (Mob mob : targetList) {
            sonicAttack.sonicWaveHurt(serverLevel, serverPlayer, mob, DAMAGE_BASE_VALUE + 6);
            serverLevel.sendParticles(ParticleTypes.SCULK_SOUL, mob.getBoundingBox().getCenter().x, mob.getBoundingBox().getCenter().y, mob.getBoundingBox().getCenter().z,
                    4, 0.5, 0.5, 0.5, 0.02);
        }

        attackCount = targetList.size();
        level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), SoundEvents.NOTE_BLOCK_HARP, SoundSource.PLAYERS,
                3.0F, (float) Math.pow(2, (double) (-12 + (3 * attackCount)) / 12));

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
