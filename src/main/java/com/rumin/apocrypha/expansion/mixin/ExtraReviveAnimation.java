package com.rumin.apocrypha.expansion.mixin;

import com.rumin.apocrypha.tags.ModItemTags;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPacketListener.class)
public class ExtraReviveAnimation {

    //    绕过对DeathProtection标签的限制实现不死图腾的跳出动画
    @Inject(method = "findTotem", at = @At(value = "HEAD"), cancellable = true)
    private static void apocrypha$getAnimation(Player player, CallbackInfoReturnable<ItemStack> cir) {
        for (InteractionHand hand : InteractionHand.values()) {
            ItemStack itemStack = player.getItemInHand(hand);
            if (itemStack.is(ModItemTags.HAS_EXTRA_REVIVE_ANIMATION)) {
                cir.setReturnValue(itemStack);
            }
        }
    }
}
