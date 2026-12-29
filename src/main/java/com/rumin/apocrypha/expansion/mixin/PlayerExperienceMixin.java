package com.rumin.apocrypha.expansion.mixin;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerExperienceMixin {

//    修改每升一级所需经验固定为36
    @Inject(method = "getXpNeededForNextLevel", at = @At("HEAD"), cancellable = true)
    private void apocrypha$fixedExperience(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(36);
    }
}
