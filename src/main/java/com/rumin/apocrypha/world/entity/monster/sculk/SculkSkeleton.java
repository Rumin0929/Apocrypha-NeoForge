package com.rumin.apocrypha.world.entity.monster.sculk;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.world.entity.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

import java.util.List;


@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class SculkSkeleton extends Skeleton implements MagicResistance {
    private static final float MAGIC_RESISTANCE = 0.4F;

    private static final int MAX_SKULLS_COUNTS = 6;

    public SculkSkeleton(EntityType<? extends Skeleton> type, Level level) {
        super(type, level);
        this.xpReward = 10;
    }

    @Override
    public float getMagicResistance() {
        return MAGIC_RESISTANCE;
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource damageSource, float amount) {
        amount = resistMagic(damageSource, amount);
        return super.hurtServer(serverLevel, damageSource, amount);
    }

    @Override
    protected int getAttackInterval() {
        return 80;
    }

    @Override
    protected int getHardAttackInterval() {
        return 60;
    }

    @SubscribeEvent
    public static void avoidHurtingSkull(LivingIncomingDamageEvent event) {
        if (event.getAmount() <= 0) return;
        if (!(event.getEntity().is(ModEntities.SCULK_SKELETON_SKULL))) return;
        if (!(event.getSource().getEntity() instanceof LivingEntity livingEntity)) return;
        if (!livingEntity.is(ModEntities.SCULK_SKELETON)) return;
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onShoot(LivingDamageEvent.Post event) {
        if (event.getHealthDamage() <= 0) return;
        if (!(event.getSource().getEntity() instanceof SculkSkeleton sculkSkeleton)) return;
        if (!(sculkSkeleton.level() instanceof ServerLevel serverLevel)) return;

        LivingEntity livingEntity = event.getEntity();
        if (hasEnoughSkull(serverLevel, livingEntity)) return;

        int spawnCount = sculkSkeleton.getRandom().nextInt(2, 5);
        for (int i = 1; i <= spawnCount; i++) {
            SculkSkeletonSkull skull = ModEntities.SCULK_SKELETON_SKULL.get().create(serverLevel, EntitySpawnReason.MOB_SUMMONED);
            if (skull == null) continue;
            skull.snapTo(livingEntity.getX() + livingEntity.getRandom().nextInt(-10, 11),
                    livingEntity.getY() + livingEntity.getRandom().nextInt(-5, 6),
                    livingEntity.getZ() + livingEntity.getRandom().nextInt(-10, 11),
                    0.0F, 0.0F);
            skull.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(skull.blockPosition()), EntitySpawnReason.MOB_SUMMONED, null);
            skull.setLimitedLife(20 * (60 + skull.getRandom().nextInt(60)));
            serverLevel.addFreshEntity(skull);
            sendParticles(serverLevel, skull);
        }
        serverLevel.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(),
                SoundEvents.TRIAL_SPAWNER_SPAWN_MOB, SoundSource.HOSTILE, 1.0F, 1.0F);
    }

    private static boolean hasEnoughSkull(ServerLevel serverLevel, LivingEntity victim) {
        List<SculkSkeletonSkull> skullList = serverLevel.getEntitiesOfClass(
                SculkSkeletonSkull.class,
                victim.getBoundingBox().inflate(15)
        );
        return skullList.size() >= MAX_SKULLS_COUNTS;
    }

    private static void sendParticles(ServerLevel serverLevel, SculkSkeletonSkull skull) {
        serverLevel.sendParticles(ParticleTypes.SOUL_FIRE_FLAME,
                skull.getX(), skull.getY(), skull.getZ(),
                10, 0.3F, 0.3F, 0.3F, 0.02);
    }
}
