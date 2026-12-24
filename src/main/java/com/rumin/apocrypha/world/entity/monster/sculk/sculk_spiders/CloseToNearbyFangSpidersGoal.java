package com.rumin.apocrypha.world.entity.monster.sculk.sculk_spiders;

import com.rumin.apocrypha.world.entity.monster.sculk.sculk_spiders.fang_spider.FangSpider;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.Path;

import java.util.EnumSet;
import java.util.List;

public class CloseToNearbyFangSpidersGoal extends Goal {
    private static final double ENGAGE_RANGE = 64;
    private static final double NEAR_RANGE = 13;

    private static final double CLOSE_TO_SPEED = 1.25;

    private final PathfinderMob mob;
    private final PathNavigation navigation;

    private Mob target;
    private int rePathCooldown;

    public CloseToNearbyFangSpidersGoal(PathfinderMob mob) {
        this.mob = mob;
        this.navigation = mob.getNavigation();
        this.setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        Mob nearestFangSpider = findNearestFangSpider();
        if (nearestFangSpider == null) return false;
        if (this.mob.distanceTo(nearestFangSpider) <= NEAR_RANGE) return false;
        this.target = nearestFangSpider;
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        Mob nearestFangSpider = this.target;
        if (nearestFangSpider == null || !nearestFangSpider.isAlive()) return false;
        double distance = this.mob.distanceTo(nearestFangSpider);
        return distance > NEAR_RANGE && distance <= ENGAGE_RANGE;
    }

    @Override
    public void start() {
        this.rePathCooldown = 0;
    }

    @Override
    public void stop() {
        this.target = null;
        this.navigation.stop();
    }

    @Override
    public void tick() {
        Mob nearestFangSpider = this.target;
        if (nearestFangSpider == null) {
            return;
        }

        this.closeTo(nearestFangSpider);
    }

    private void closeTo(Mob nearestFangSpider) {
        if (--this.rePathCooldown > 0 && !this.navigation.isDone()) {
            this.navigation.setSpeedModifier(CLOSE_TO_SPEED);
            return;
        }
        this.rePathCooldown = 5;

        this.navigation.moveTo(nearestFangSpider.getX(), nearestFangSpider.getY(), nearestFangSpider.getZ(), CLOSE_TO_SPEED);
    }

    private Mob findNearestFangSpider() {
        if (!(this.mob.level() instanceof ServerLevel serverLevel)) return null;
        List<FangSpider> fangSpiderList = serverLevel.getEntitiesOfClass(
                FangSpider.class,
                this.mob.getBoundingBox().inflate(ENGAGE_RANGE));

        Mob nearestFangSpider = null;
        double nearestDistance = 0;
        for (Mob fangSpider : fangSpiderList) {
            Path path = this.navigation.createPath(fangSpider, (int) ENGAGE_RANGE);
            if (path == null) continue;
            if (!path.canReach()) continue;

            double distance = this.mob.distanceTo(fangSpider);
            if (nearestDistance == 0 || distance < nearestDistance) {
                nearestFangSpider = fangSpider;
                nearestDistance = distance;
            }
        }
        return nearestFangSpider;
    }
}
