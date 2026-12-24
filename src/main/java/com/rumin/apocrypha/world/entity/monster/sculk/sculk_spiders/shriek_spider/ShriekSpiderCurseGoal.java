package com.rumin.apocrypha.world.entity.monster.sculk.sculk_spiders.shriek_spider;

import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import net.minecraft.core.particles.ShriekParticleOption;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class ShriekSpiderCurseGoal extends Goal {
    private static final double ENGAGE_RANGE = 32.0;
    private static final double KEEP_AWAY_RANGE = 13.0;
    private static final double MAX_CURSE_RANGE = 30.0;

    private static final int CHARGE_TICKS_NEED = 60;
    private static final int COOLDOWN_TICKS_NEED = 220;
    private static final int STAGGER_TICKS_NEED = 30;
    private static final int CURSE_TICKS = 260;
    private static final int FORCE_CHARGE_TICKS = -100;

    private static final double KEEP_AWAY_SPEED = 1.3;

    private final PathfinderMob mob;
    private final PathNavigation navigation;

    private enum State {WAIT, CHARGE}

    private State state = State.WAIT;
    private Player target;
    private int cooldown;
    private int chargeTicks;
    private int rePathCooldown;

    public ShriekSpiderCurseGoal(PathfinderMob mob) {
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
        this.target = player;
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
        this.state = State.WAIT;
        this.chargeTicks = 0;
        this.rePathCooldown = 0;
    }

    @Override
    public void stop() {
        this.state = State.WAIT;
        this.chargeTicks = 0;
        this.target = null;
        this.rePathCooldown = 0;
        this.navigation.stop();
    }

    @Override
    public void tick() {
        this.cooldown--;


        Player player = this.findEngagedPlayer();
        if (player == null) {
            this.state = State.WAIT;
            return;
        }

        double distance = this.mob.distanceTo(player);

        if (this.state == State.WAIT) {
            if (distance < KEEP_AWAY_RANGE) {
                this.stepAway(player);
            } else if (!this.navigation.isDone()) {
                this.navigation.stop();
            }
            this.mob.getLookControl().setLookAt(player, 30.0F, 30.0F);

            if (this.cooldown <= 0 && distance >= KEEP_AWAY_RANGE) {
                this.beginCharge();
                return;
            }
            if (this.cooldown <= FORCE_CHARGE_TICKS) {
                this.beginCharge();
                return;
            }
        }

        if (this.state == State.CHARGE) {
            if (!this.navigation.isDone()) {
                this.navigation.stop();
            }
            if (--chargeTicks <= 0) {
                this.curse(player);
            }
        }
    }

    private Player findEngagedPlayer() {
        if (!(this.mob.level() instanceof ServerLevel serverLevel)) return null;
        return serverLevel.getNearestPlayer(this.mob.getX(), this.mob.getY(), this.mob.getZ(),
                ENGAGE_RANGE, EntitySelector.NO_CREATIVE_OR_SPECTATOR);
    }

    private void stepAway(Player player) {
        if (--this.rePathCooldown > 0 && !this.navigation.isDone()) {
            this.navigation.setSpeedModifier(KEEP_AWAY_SPEED);
            return;
        }
        this.rePathCooldown = 10;

        Vec3 position = LandRandomPos.getPosAway(this.mob, 13, 4, player.position());
        if (position != null) {
            this.navigation.moveTo(position.x, position.y, position.z, KEEP_AWAY_SPEED);
            return;
        }

        Vec3 direction = new Vec3(this.mob.getX() - player.getX(), 0.0, this.mob.getZ() - player.getZ());
        if (direction.lengthSqr() < 1.0E-4) return;
        direction = direction.normalize().scale(13.0);
        this.navigation.moveTo(this.mob.getX() + direction.x, this.mob.getY(), this.mob.getZ() + direction.z, KEEP_AWAY_SPEED);
    }

    private void beginCharge() {
        this.navigation.setSpeedModifier(0);
        this.navigation.stop();
        this.state = State.CHARGE;
        this.chargeTicks = CHARGE_TICKS_NEED;
        this.mob.playSound(SoundEvents.SCULK_SHRIEKER_SHRIEK, 3.0F, 1.0F);

        if (!(this.mob.level() instanceof ServerLevel serverLevel)) return;
        for (int i = 1; i <= 6; i++) {
            serverLevel.sendParticles(new ShriekParticleOption((i - 1) * 10), this.mob.getX(), this.mob.getY() + 1, this.mob.getZ(), 1, 0.0, 0.0, 0.0, 0.0);
        }
    }

    public void interruptCharge() {
        if (this.state != State.CHARGE) return;
        this.state = State.WAIT;
        this.chargeTicks = 0;
        this.cooldown = STAGGER_TICKS_NEED;
    }

    private void curse(Player player) {
        this.state = State.WAIT;
        this.cooldown = COOLDOWN_TICKS_NEED;

        if (this.mob.distanceTo(player) > MAX_CURSE_RANGE) return;

        if (!(player instanceof ServerPlayer serverPlayer)) return;
        serverPlayer.addEffect(new MobEffectInstance(ApocryphaMobEffects.FANG_TARGET, 400, 0, false, false, false));

        serverPlayer.addEffect(new MobEffectInstance(MobEffects.DARKNESS, CURSE_TICKS, 0));
        serverPlayer.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, CURSE_TICKS, 1));
        serverPlayer.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, CURSE_TICKS, 0));
    }
}
