package com.rumin.apocrypha.entity.monster.sculk;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;
import java.util.List;

public class CloseToPlayerGoal extends Goal {
    private static final double ENGAGE_RANGE = 32;
    private static final double CLOSE_TO_SPEED = 0.7;

    private final PathfinderMob mob;

    private Player target;
    private int rePathCooldown;

    public CloseToPlayerGoal(PathfinderMob mob) {
        this.mob = mob;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public boolean canUse() {
        Player nearestplayer = findNearestPlayer();
        if (nearestplayer == null) return false;
        this.target = nearestplayer;
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        Player player = this.target;
        if (player == null || !player.isAlive() || player.isSpectator() || player.isCreative()) return false;
        double distance = this.mob.distanceTo(player);
        return distance <= ENGAGE_RANGE;
    }

    @Override
    public void start() {
        this.rePathCooldown = 0;
        Vec3 eyePosition = this.target.getEyePosition();
        this.mob.getMoveControl().setWantedPosition(eyePosition.x, eyePosition.y, eyePosition.z, CLOSE_TO_SPEED);
    }

    @Override
    public void stop() {
        this.target = null;
        this.mob.getMoveControl().setWait();
    }

    @Override
    public void tick() {
        Player player = this.target;
        if (player == null) {
            return;
        }
        if (!(this.mob.level() instanceof ServerLevel serverLevel)) return;

        this.closeTo(player);
        this.mob.getLookControl().setLookAt(player);
        if (this.mob.getBoundingBox().intersects(player.getBoundingBox())) {
            this.mob.doHurtTarget(serverLevel, player);
            this.mob.hurtServer(serverLevel, serverLevel.damageSources().generic(), Float.MAX_VALUE);
        }
    }

    private void closeTo(Player player) {
        if (--this.rePathCooldown > 0) return;
        this.rePathCooldown = 10;
        Vec3 eyePosition = player.getEyePosition();
        this.mob.getMoveControl().setWantedPosition(eyePosition.x, eyePosition.y, eyePosition.z, CLOSE_TO_SPEED);
    }

    private Player findNearestPlayer() {
        if (!(this.mob.level() instanceof ServerLevel serverLevel)) return null;
        List<Player> playerList = serverLevel.getEntitiesOfClass(
                Player.class, this.mob.getBoundingBox().inflate(ENGAGE_RANGE)
        );
        if (playerList.isEmpty()) return null;

        double nearestDistance = 0;
        Player nearestplayer = null;
        for (Player player : playerList) {
            double distance = this.mob.distanceTo(player);
            if (nearestDistance == 0 || distance < nearestDistance) {
                nearestplayer = player;
                nearestDistance = distance;
            }
        }
        return nearestplayer;
    }
}
