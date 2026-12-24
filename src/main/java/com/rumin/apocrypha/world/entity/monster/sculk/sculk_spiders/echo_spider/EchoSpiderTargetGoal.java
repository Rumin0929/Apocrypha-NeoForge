package com.rumin.apocrypha.world.entity.monster.sculk.sculk_spiders.echo_spider;

import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;

public class EchoSpiderTargetGoal extends NearestAttackableTargetGoal<Player> {
    public EchoSpiderTargetGoal(Mob mob) {
        super(mob, Player.class, 0, true, false,
                (target, level) -> EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target));
    }

    private static final double LOCK_RANGE = 2.0;

    @Override
    protected double getFollowDistance() {
        return LOCK_RANGE;
    }
}
