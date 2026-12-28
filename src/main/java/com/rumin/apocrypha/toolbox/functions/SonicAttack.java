package com.rumin.apocrypha.toolbox.functions;

import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.Vec3;

public class SonicAttack {
    public SonicAttack() {
    }

    private static Holder<DamageType> sonicWaveDamageType = null;

    private Holder<DamageType> getSonicWaveDamageType(ServerLevel serverLevel) {
        if (sonicWaveDamageType == null) {
            sonicWaveDamageType = serverLevel.registryAccess()
                    .lookupOrThrow(Registries.DAMAGE_TYPE)
                    .getOrThrow(ResourceKey.create(
                            Registries.DAMAGE_TYPE,
                            Identifier.fromNamespaceAndPath("apocrypha", "sonic_wave")
                    ));
        }
        return sonicWaveDamageType;
    }

    public void sonicBoomHurt(ServerLevel serverLevel, LivingEntity attacker, LivingEntity victim, float damage) {
        victim.hurtServer(serverLevel, serverLevel.damageSources().sonicBoom(attacker), damage);
    }

    public void sonicWaveHurt(ServerLevel serverLevel, LivingEntity attacker, LivingEntity victim, float damage) {
        Holder<DamageType> sonicWave = getSonicWaveDamageType(serverLevel);
        victim.hurtServer(serverLevel, new DamageSource(sonicWave, attacker), damage);
    }

    public void push(LivingEntity attacker, LivingEntity victim, double knockbackVertical, double knockbackHorizonal) {
        Vec3 source = attacker.getEyePosition();
        Vec3 delta = victim.getEyePosition().subtract(source);
        double distance = delta.length();
        if (distance < 1.0E-4) return;
        Vec3 direction = delta.normalize();

        double resist = victim.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE);
        knockbackVertical = knockbackVertical * (1 - resist);
        knockbackHorizonal = knockbackHorizonal * (1 - resist);

        victim.push(direction.x * knockbackHorizonal, direction.y * knockbackVertical, direction.z * knockbackHorizonal);
    }

    public void sendParticles(ServerLevel serverLevel, LivingEntity attacker, LivingEntity victim) {
        Vec3 source = attacker.getEyePosition();
        Vec3 delta = victim.getEyePosition().subtract(source);
        double distance = delta.length();
        if (distance < 1.0E-4) return;
        Vec3 direction = delta.normalize();

        int steps = Mth.floor(distance) + 7;
        for (int i = 1; i < steps; i++) {
            Vec3 position = source.add(direction.scale(i));
            serverLevel.sendParticles(ParticleTypes.SONIC_BOOM, position.x, position.y, position.z, 1, 0.0, 0.0, 0.0, 0.0);
        }
    }
}
