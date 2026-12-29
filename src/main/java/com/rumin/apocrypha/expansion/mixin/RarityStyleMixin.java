package com.rumin.apocrypha.expansion.mixin;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.Rarity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.UnaryOperator;

@Mixin(Rarity.class)
public class RarityStyleMixin {

//    修改Uncommon稀有度的显示颜色为绿色
    @Inject(method = "getStyleModifier", at = @At("HEAD"), cancellable = true)
    private void apocrypha$recolorVanillaRarity(CallbackInfoReturnable<UnaryOperator<Style>> cir) {
        Rarity self = (Rarity) (Object) this;
        if (self == Rarity.UNCOMMON) {
            cir.setReturnValue(style -> style.withColor(ChatFormatting.GREEN));
        }
    }
}
