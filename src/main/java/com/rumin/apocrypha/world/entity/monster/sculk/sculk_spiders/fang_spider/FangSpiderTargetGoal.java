package com.rumin.apocrypha.world.entity.monster.sculk.sculk_spiders.fang_spider;

import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;

public class FangSpiderTargetGoal extends NearestAttackableTargetGoal<Player> {
    public FangSpiderTargetGoal(Mob mob) {
        super(mob, Player.class, 0, false, false,
                (target, level) -> EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target)
                        && target.hasEffect(ApocryphaMobEffects.FANG_TARGET));
    }

    private static final double LOCK_RANGE = 32.0;

    @Override
    public boolean canUse() {
        if (!super.canUse()) return false;
        if (this.target == null) return false;
        return this.target.hasEffect(ApocryphaMobEffects.FANG_TARGET);
    }

    @Override
    public boolean canContinueToUse() {
        if (!super.canContinueToUse()) return false;
        if (this.mob.getTarget() == null) return false;
        return this.mob.getTarget().hasEffect(ApocryphaMobEffects.FANG_TARGET);
    }

    @Override
    public double getFollowDistance() {
        return LOCK_RANGE;
    }
}
