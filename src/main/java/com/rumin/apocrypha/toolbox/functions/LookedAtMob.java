package com.rumin.apocrypha.toolbox.functions;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public enum LookedAtMob {
    LOVERS_CARD(12),
    ECHO_STAFF(30);

    private final double findRadius;

    LookedAtMob(double FIND_RADIUS) {
        this.findRadius = FIND_RADIUS;
    }

    public Mob findMob(ServerPlayer serverPlayer) {
        ServerLevel serverLevel = serverPlayer.level();
        List<Mob> nearbyMobs = serverLevel.getEntitiesOfClass(Mob.class, serverPlayer.getBoundingBox().inflate(findRadius));

        Vec3 lookDirection = serverPlayer.getLookAngle();
        Vec3 eyePosition = serverPlayer.getEyePosition();

        Mob targetMob = null;
        double bestDotProduct = 0.9;

        for (Mob mob : nearbyMobs) {
            Vec3 directionToMob = mob.getBoundingBox().getCenter()
                    .subtract(eyePosition)
                    .normalize();

            double dotProduct = lookDirection.dot(directionToMob);
            if (dotProduct > bestDotProduct) {
                targetMob = mob;
                bestDotProduct = dotProduct;
            }
        }

        return targetMob;
    }
}

