package com.rumin.apocrypha.world.entity.monster.sculk.sculk_spiders.shriek_spider;

import com.rumin.apocrypha.world.entity.monster.sculk.MagicResistance;
import com.rumin.apocrypha.world.entity.monster.sculk.sculk_spiders.CloseToNearbyFangSpidersGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class ShriekSpider extends Spider implements MagicResistance {
    private static final float MAGIC_RESISTANCE = 0.6F;

    public ShriekSpider(EntityType<? extends Spider> type, Level level) {
        super(type, level);
        this.xpReward = 12;
    }

    @Override
    public float getMagicResistance() {
        return MAGIC_RESISTANCE;
    }

    private ShriekSpiderCurseGoal curseGoal;

    @Override
    protected void registerGoals() {
        this.curseGoal = new ShriekSpiderCurseGoal(this);

        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, this.curseGoal);
        this.goalSelector.addGoal(2, new CloseToNearbyFangSpidersGoal(this));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 12));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource damageSource, float amount) {
        amount = resistMagic(damageSource, amount);
        boolean hurt = super.hurtServer(serverLevel, damageSource, amount);
        if (hurt && this.curseGoal != null) {
            this.curseGoal.interruptCharge();
        }
        return hurt;
    }
}
