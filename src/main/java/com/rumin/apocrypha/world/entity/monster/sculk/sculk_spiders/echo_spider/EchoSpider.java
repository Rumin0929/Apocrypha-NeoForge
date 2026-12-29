package com.rumin.apocrypha.world.entity.monster.sculk.sculk_spiders.echo_spider;

import com.rumin.apocrypha.world.entity.monster.sculk.MagicResistance;
import com.rumin.apocrypha.world.entity.monster.sculk.sculk_spiders.CloseToNearbyFangSpidersGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class EchoSpider extends Spider implements MagicResistance {
    private static final float MAGIC_RESISTANCE = 0.6F;

    public EchoSpider(EntityType<? extends Spider> type, Level level) {
        super(type, level);
        this.xpReward = 12;
    }

    private EchoSpiderSonicGoal sonicGoal;

    @Override
    public float getMagicResistance() {
        return MAGIC_RESISTANCE;
    }


    @Override
    protected void registerGoals() {
        this.sonicGoal = new EchoSpiderSonicGoal(this);

        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, this.sonicGoal);
        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0, false));
        this.goalSelector.addGoal(4, new CloseToNearbyFangSpidersGoal(this));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new EchoSpiderTargetGoal(this));
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource damageSource, float amount) {
        amount = resistMagic(damageSource, amount);
        boolean hurt = super.hurtServer(serverLevel, damageSource, amount);
        if (hurt && this.sonicGoal != null) {
            this.sonicGoal.interruptCharge();
        }
        return hurt;
    }
}
