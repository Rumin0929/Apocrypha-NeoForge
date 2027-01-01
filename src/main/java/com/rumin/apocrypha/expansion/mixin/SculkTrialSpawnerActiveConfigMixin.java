package com.rumin.apocrypha.expansion.mixin;

import com.rumin.apocrypha.toolbox.config.SculkTrialSpawnerConfig;
import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.TrialSpawnerBlockEntity;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawner;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawnerConfig;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TrialSpawner.class)
public abstract class SculkTrialSpawnerActiveConfigMixin {
    @Shadow
    @Final
    private TrialSpawner.StateAccessor stateAccessor;

    @Shadow
    private boolean isOminous;

    @Shadow
    public abstract boolean isOminous();

    @Inject(method = "activeConfig", at = @At("RETURN"), cancellable = true)
    private void apocrypha$useSculkOmenConfig(CallbackInfoReturnable<TrialSpawnerConfig> cir) {
        if (!(this.stateAccessor instanceof TrialSpawnerBlockEntity blockEntity)) return;
        if (!(blockEntity.getLevel() instanceof ServerLevel serverLevel)) return;

        BlockPos blockPos = blockEntity.getBlockPos();
        double range = blockEntity.getTrialSpawner().getRequiredPlayerRange();
        double rangeSqr = range * range;

        for (ServerPlayer serverPlayer : serverLevel.getPlayers(p -> p.hasEffect(ApocryphaMobEffects.SCULK_OMEN))) {
            if (serverPlayer.distanceToSqr(Vec3.atCenterOf(blockPos)) <= rangeSqr) {
                cir.setReturnValue(SculkTrialSpawnerConfig.CONFIG);
                return;
            }
        }
    }
}
