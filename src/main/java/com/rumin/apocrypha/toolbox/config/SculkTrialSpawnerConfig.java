package com.rumin.apocrypha.toolbox.config;

import com.rumin.apocrypha.world.entity.ModEntities;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.SpawnData;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawnerConfig;

import java.util.List;
import java.util.Optional;

public final class SculkTrialSpawnerConfig {
    public SculkTrialSpawnerConfig() {
    }

    private static SpawnData spawnData(EntityType<?> type) {
        CompoundTag compoundTag = new CompoundTag();
        compoundTag.putString("id", BuiltInRegistries.ENTITY_TYPE.getKey(type).toString());
        return new SpawnData(compoundTag, Optional.empty(), Optional.empty());
    }

    public record WavePattern(List<SpawnData> sequence) {
        public SpawnData forIndex(int index) {
            return sequence.get(index % sequence.size());
        }
    }

    public static final List<WavePattern> PATTERNS = List.of(
            new WavePattern(List.of(
                    spawnData(ModEntities.SCULK_ZOMBIE.get()),
                    spawnData(ModEntities.SCULK_ZOMBIE.get()),
                    spawnData(ModEntities.SCULK_ZOMBIE.get()),
                    spawnData(ModEntities.SCULK_ZOMBIE.get()),
                    spawnData(ModEntities.SCULK_ZOMBIE.get()),
                    spawnData(ModEntities.SCULK_ZOMBIE.get())
            )),
            new WavePattern(List.of(
                    spawnData(ModEntities.SCULK_SKELETON.get()),
                    spawnData(ModEntities.SCULK_SKELETON.get()),
                    spawnData(ModEntities.SCULK_ZOMBIE.get()),
                    spawnData(ModEntities.SCULK_ZOMBIE.get()),
                    spawnData(ModEntities.SCULK_SKELETON.get()),
                    spawnData(ModEntities.SCULK_ZOMBIE.get())
            )),
            new WavePattern(List.of(
                    spawnData(ModEntities.FANG_SPIDER.get()),
                    spawnData(ModEntities.FANG_SPIDER.get()),
                    spawnData(ModEntities.ECHO_SPIDER.get()),
                    spawnData(ModEntities.SHRIEK_SPIDER.get()),
                    spawnData(ModEntities.FANG_SPIDER.get()),
                    spawnData(ModEntities.FANG_SPIDER.get())
            )),
            new WavePattern(List.of(
                    spawnData(ModEntities.SCULK_ZOMBIE.get()),
                    spawnData(ModEntities.SCULK_ZOMBIE.get()),
                    spawnData(ModEntities.SCULK_ZOMBIE.get()),
                    spawnData(ModEntities.SCULK_SKELETON.get()),
                    spawnData(ModEntities.SCULK_SKELETON.get()),
                    spawnData(ModEntities.SCULK_ZOMBIE.get())
            ))
    );

    public static final TrialSpawnerConfig CONFIG = TrialSpawnerConfig.builder()
            .spawnRange(4)
            .ticksBetweenSpawn(20)
            .totalMobs(6)
            .totalMobsAddedPerPlayer(0.5F)
            .simultaneousMobs(4)
            .simultaneousMobsAddedPerPlayer(0)
            .build();
}
