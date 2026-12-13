package com.rumin.apocrypha.entity.sculk;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class EchoSpiderSonicGoal extends Goal {
    private static final double BITE_RANGE = 2.0;
    private static final double SAFE_RANGE = 7.0;
    private static final double STOP_RANGE = 8.0;
    private static final double ENGAGE_RANGE = 16.0;
    private static final double MAX_ATTACK_RANGE = 30.0;

    private static final int CHARGE_TICKS = 60;
    private static final int COOLDOWN_TICKS = 160;
    private static final int STAGGER_TICKS = 30;

    private static final double FLEE_SPEED = 1.25;
    private static final double BACKOFF_SPEED = 0.75;
    private static final float DAMAGE = 8.0F;

    private enum State {IDLE, WAIT, FLEE, CHARGE}

    private final PathfinderMob mob;
    private final PathNavigation navigation;

    private State state = State.IDLE;
    private Player target;
    private int chargeTicks;
    private int cooldown;
    private int repathCooldown;

    public EchoSpiderSonicGoal(PathfinderMob mob) {
        this.mob = mob;
        this.navigation = mob.getNavigation();
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public boolean canUse() {
        Player player = this.findEngagedPlayer();
        if (player == null) return false;
        if (this.mob.distanceTo(player) <= BITE_RANGE) return false;
        this.target = player;
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        Player player = this.target;
        if (player == null || !player.isAlive() || player.isSpectator()) return false;
        double distance = this.mob.distanceTo(player);
        return distance > BITE_RANGE && distance <= ENGAGE_RANGE;
    }

    @Override
    public void start() {
        this.state = State.IDLE;
        this.chargeTicks = 0;
        this.repathCooldown = 0;
    }

    @Override
    public void stop() {
        this.state = State.IDLE;
        this.chargeTicks = 0;
        this.target = null;
        this.navigation.stop();
    }

    @Override
    public void tick() {
        if (this.cooldown > 0) {
            this.cooldown--;
        }
        Player player = this.target;
        if (player == null) {
            this.state = State.IDLE;
            return;
        }
        double distance = this.mob.distanceTo(player);

        if (this.state == State.CHARGE) {
            this.mob.getLookControl().setLookAt(player, 30.0F, 30.0F);
            if (distance < SAFE_RANGE) {
                this.stepAway(player, BACKOFF_SPEED);
            } else if (!this.navigation.isDone()) {
                this.navigation.stop();
            }
            if (--this.chargeTicks <= 0) {
                this.fire(player);
            }
            return;
        }

        if (this.cooldown > 0) {
            this.state = State.WAIT;
            if (distance < STOP_RANGE) {
                this.stepAway(player, FLEE_SPEED);
            } else if (!this.navigation.isDone()) {
                this.navigation.stop();
            }
            this.mob.getLookControl().setLookAt(player, 30.0F, 30.0F);
            return;
        }

        if (distance < SAFE_RANGE) {
            this.state = State.FLEE;
            this.stepAway(player, FLEE_SPEED);
            return;
        }

        this.beginCharge();
    }

    private Player findEngagedPlayer() {
        if (!(this.mob.level() instanceof ServerLevel serverLevel)) return null;
        return serverLevel.getNearestPlayer(this.mob.getX(), this.mob.getY(), this.mob.getZ(),
                ENGAGE_RANGE, EntitySelector.NO_CREATIVE_OR_SPECTATOR);
    }

    private void stepAway(Player player, double speed) {
        if (--this.repathCooldown > 0 && !this.navigation.isDone()) {
            this.navigation.setSpeedModifier(speed);
            return;
        }
        this.repathCooldown = 10;

        Vec3 position = DefaultRandomPos.getPosAway(this.mob, 8, 4, player.position());
        if (position != null) {
            this.navigation.moveTo(position.x, position.y, position.z, speed);
            return;
        }

        Vec3 direction = new Vec3(this.mob.getX() - player.getX(), 0.0, this.mob.getZ() - player.getZ());
        if (direction.lengthSqr() < 1.0E-4) return;
        direction = direction.normalize().scale(8.0);
        this.navigation.moveTo(this.mob.getX() + direction.x, this.mob.getY(), this.mob.getZ() + direction.z, speed);
    }

    private void fire(Player player) {
        this.state = State.WAIT;
        this.cooldown = COOLDOWN_TICKS;

        if (!(this.mob.level() instanceof ServerLevel serverLevel)) return;

        Vec3 source = this.mob.getEyePosition();
        Vec3 delta = player.getEyePosition().subtract(source);
        double distance = delta.length();
        if (distance < 1.0E-4) return;
        Vec3 direction = delta.normalize();

        int steps = Mth.floor(distance) + 7;
        for (int i = 1; i < steps; i++) {
            Vec3 position = source.add(direction.scale(i));
            serverLevel.sendParticles(ParticleTypes.SONIC_BOOM, position.x, position.y, position.z, 1, 0.0, 0.0, 0.0, 0.0);
        }
        this.mob.playSound(SoundEvents.WARDEN_SONIC_BOOM, 3.0F, 1.0F);

        if (distance > MAX_ATTACK_RANGE) return;

        if (player.hurtServer(serverLevel, serverLevel.damageSources().sonicBoom(this.mob), DAMAGE)) {
            double resist = player.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE);
            player.push(direction.x * 2.5 * (1.0 - resist),
                    0.5 * (1.0 - resist),
                    direction.z * 2.5 * (1.0 - resist));
        }
    }

    private void beginCharge() {
        this.state = State.CHARGE;
        this.chargeTicks = CHARGE_TICKS;
        this.navigation.stop();
        this.mob.playSound(SoundEvents.WARDEN_SONIC_CHARGE, 3.0F, 1.0F);
    }

    public void interruptCharge() {
        if (this.state != State.CHARGE) return;
        this.state = State.WAIT;
        this.chargeTicks = 0;
        this.cooldown = STAGGER_TICKS;
        this.navigation.stop();
    }
}
