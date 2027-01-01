package com.rumin.apocrypha.world.entity.monster.sculk;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.toolbox.util.ExpManager;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class SculkZombie extends Zombie implements MagicResistance {
    private static final float MAGIC_RESISTANCE = 0.4F;

    private static final int SUCK_MULTIPLIER_EASY = 3;
    private static final int SUCK_MULTIPLIER_NORMAL = 4;
    private static final int SUCK_MULTIPLIER_HARD = 5;

    public SculkZombie(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
        this.xpReward = 10;
    }

    @Override
    public float getMagicResistance() {
        return MAGIC_RESISTANCE;
    }

    @Override
    public boolean hurtServer(ServerLevel serverLevel, DamageSource damageSource, float amount) {
        amount = resistMagic(damageSource, amount);
        return super.hurtServer(serverLevel, damageSource, amount);
    }

    @SubscribeEvent
    public static void experienceSuck(LivingDamageEvent.Post event) {
        if (!(event.getSource().getEntity() instanceof SculkZombie sculkZombie)) return;
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        if (event.getHealthDamage() <= 0) return;

        Difficulty difficulty = serverPlayer.level().getDifficulty();
        int suckMultiplier;
        switch (difficulty) {
            case EASY:
                suckMultiplier = SUCK_MULTIPLIER_EASY;
                break;
            case NORMAL:
                suckMultiplier = SUCK_MULTIPLIER_NORMAL;
                break;
            case HARD:
                suckMultiplier = SUCK_MULTIPLIER_HARD;
                break;
            default:
                return;
        }

        int suckAmount = Math.round(event.getHealthDamage() * suckMultiplier);
        ExpManager.handleExperienceCost(serverPlayer, suckAmount);
        serverPlayer.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 0));

        sculkZombie.playSound(SoundEvents.SCULK_BLOCK_CHARGE, 1.5F, 1.0F);
        ServerLevel serverLevel = serverPlayer.level();
        serverLevel.sendParticles(ParticleTypes.SCULK_SOUL,
                serverPlayer.getX(), serverPlayer.getY() + 1.5, serverPlayer.getZ(),
                9, 0.5, 0.1, 0.5, 0.02);
    }
}
