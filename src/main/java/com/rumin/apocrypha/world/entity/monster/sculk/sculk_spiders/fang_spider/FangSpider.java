package com.rumin.apocrypha.world.entity.monster.sculk.sculk_spiders.fang_spider;

import com.rumin.apocrypha.world.entity.monster.sculk.MagicResistance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class FangSpider extends Spider implements MagicResistance {
    private static final float MAGIC_RESISTANCE = 0.2F;

    public FangSpider(EntityType<? extends Spider> type, Level level) {
        super(type, level);
        this.xpReward = 12;
    }

    @Override
    public float getMagicResistance() {
        return MAGIC_RESISTANCE;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(3, new LeapAtTargetGoal(this, 0.4F));
        this.goalSelector.addGoal(4, new MeleeAttackGoal(this, 1.0, true));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this, new Class[0]));
        this.targetSelector.addGoal(1, new FangSpiderTargetGoal(this));
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource damageSource, float amount) {
        amount = resistMagic(damageSource, amount);
        return super.hurtServer(serverLevel, damageSource, amount);
    }
}
