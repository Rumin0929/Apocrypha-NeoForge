package com.rumin.apocrypha.toolbox.functions;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

import java.util.ArrayList;
import java.util.List;

public enum RainFireAndBrimstone {
    JUDGEMENT_CARD(12, 4, 7, 60),
    SODOM_FIRE_AND_BRIMSTONE(12, 4, 7, 11);

    private final double selectRadius;
    private final int selectCountOrigin;
    private final int selectCountBound;
    private final float damage;

    RainFireAndBrimstone(double selectRadius, int selectCountOrigin, int selectCountBound, float damage) {
        this.selectRadius = selectRadius;
        this.selectCountOrigin = selectCountOrigin;
        this.selectCountBound = selectCountBound;
        this.damage = damage;
    }

    public List<BlockPos> selectTarget(ServerLevel serverLevel, Player player) {
        List<BlockPos> blockPosList = new ArrayList<>();
        int count = player.getRandom().nextInt(selectCountOrigin, selectCountBound);
        List<Mob> mobs = serverLevel.getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(selectRadius));
        int size = mobs.size();
        if (size < count) {
            count = size;
        }
        int index = 0;
        for (Mob mob : mobs) {
            index++;
            if (index > size - count) {
                count--;
                BlockPos centerPosition = mob.blockPosition();
                blockPosList.add(centerPosition);
                continue;
            }
            if (count == 0) continue;
            if (mob.getRandom().nextBoolean()) {
                count--;
                BlockPos centerPosition = mob.blockPosition();
                blockPosList.add(centerPosition);
                continue;
            }
        }

        return blockPosList;
    }

    public void destroyTarget(BlockPos centerPosition, ServerLevel serverLevel, Player player) {
        AABB column = new AABB(
                centerPosition.getX() - 1, serverLevel.getMinY(), centerPosition.getZ() - 1,
                centerPosition.getX() + 2, serverLevel.getMaxY() + 1, centerPosition.getZ() + 2
        );

        Holder<DamageType> type = serverLevel.registryAccess()
                .lookupOrThrow(Registries.DAMAGE_TYPE)
                .getOrThrow(ResourceKey.create(
                        Registries.DAMAGE_TYPE,
                        Identifier.fromNamespaceAndPath("minecraft", "generic_kill")
                ));

        List<Mob> mobs = serverLevel.getEntitiesOfClass(Mob.class, column);
        for (Mob mob : mobs) {
            mob.hurtServer(serverLevel, new DamageSource(type, player), damage);
        }

        for (int i = 0; i < 8; i++) {
            double layerY = centerPosition.getY() + i * 0.6;
            serverLevel.sendParticles(new DustParticleOptions(0xFF2A00, 1.6F),
                    centerPosition.getX(), layerY, centerPosition.getZ(), 8, 0.7, 0.1, 0.7, 0.0);
            serverLevel.sendParticles(ParticleTypes.FLAME,
                    centerPosition.getX(), layerY, centerPosition.getZ(), 3, 0.5, 0.1, 0.5, 0.02);
        }
    }
}
