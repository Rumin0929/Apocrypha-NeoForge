package com.rumin.apocrypha.world.entity.monster.sculk;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.level.Level;

public class SculkSkeletonSkull extends Vex implements MagicResistance {
    private static final float MAGIC_RESISTANCE = 0.4F;

    public SculkSkeletonSkull(EntityType<? extends Vex> type, Level level) {
        super(type, level);
        this.xpReward = 0;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 6.0F)
                .add(Attributes.ATTACK_DAMAGE, 8.0F);
    }

    @Override
    public float getMagicResistance() {
        return MAGIC_RESISTANCE;
    }

    @Override
    public void tick() {
        this.noPhysics = true;
        super.tick();
        this.noPhysics = false;
        this.setNoGravity(true);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new CloseToPlayerGoal(this));
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.STRAY_AMBIENT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.SCULK_CATALYST_BLOOM;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.SCULK_CLICKING_STOP;
    }

    @Override
    protected void populateDefaultEquipmentSlots(RandomSource random, DifficultyInstance difficulty) {
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource damageSource, float amount) {
        amount = resistMagic(damageSource, amount);
        boolean hurt = super.hurtServer(serverLevel, damageSource, amount);
        if (hurt && !damageSource.is(DamageTypes.STARVE)) {
            this.sendHurtParticles(serverLevel, this);
        }
        return hurt;
    }

    private void sendHurtParticles(ServerLevel serverLevel, SculkSkeletonSkull skull) {
        serverLevel.sendParticles(ParticleTypes.SOUL_FIRE_FLAME,
                skull.getX(), skull.getY(), skull.getZ(),
                8, 0.1F, 0.2F, 0.1F, 0.02);
    }
}
