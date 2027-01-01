package com.rumin.apocrypha.expansion.mixin;

import com.rumin.apocrypha.toolbox.config.SculkTrialSpawnerConfig;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.SpawnData;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawner;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawnerStateData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.Optional;

@Mixin(TrialSpawnerStateData.class)
public class SculkTrialSpawnerSpawnPatternMixin {
    @Shadow
    int totalMobsSpawned;

    @Shadow
    Optional<SpawnData> nextSpawnData;

    @Unique
    private SculkTrialSpawnerConfig.WavePattern apocrypha$pattern;

    @Inject(method = "getOrCreateNextSpawnData", at = @At("HEAD"), cancellable = true)
    private void apocrypha$pickByPattern(
            TrialSpawner trialSpawner,
            RandomSource randomSource,
            CallbackInfoReturnable<SpawnData> cir
    ) {
        if (trialSpawner.activeConfig() != SculkTrialSpawnerConfig.CONFIG) return;

        if (this.totalMobsSpawned == 0 || this.apocrypha$pattern == null) {
            List<SculkTrialSpawnerConfig.WavePattern> patterns = SculkTrialSpawnerConfig.PATTERNS;
            this.apocrypha$pattern = patterns.get(randomSource.nextInt(patterns.size()));
        }

        SpawnData chosenData = this.apocrypha$pattern.forIndex(this.totalMobsSpawned);

        this.nextSpawnData = Optional.of(chosenData);
        cir.setReturnValue(chosenData);
    }
}
