package com.rumin.apocrypha.expansion.mixin;

import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class GhostStopNaturalHealMixin {

//    当玩家有幽灵buff时禁用自然回血
    @Inject(method = "canHealNaturally", at = @At("HEAD"), cancellable = true)
    public void apocrypha$ghostStopNaturalHeal(CallbackInfoReturnable<Boolean> cir) {
        if (!((Object) this instanceof ServerPlayer serverPlayer)) return;
        if (!serverPlayer.hasEffect(ApocryphaMobEffects.GHOST)) return;

        cir.setReturnValue(false);
    }
}
