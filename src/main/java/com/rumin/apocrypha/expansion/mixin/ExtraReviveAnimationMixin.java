package com.rumin.apocrypha.expansion.mixin;

import com.rumin.apocrypha.attachment.ModAttachments;
import com.rumin.apocrypha.toolbox.util.ExtraReviveAnimationId;
import com.rumin.apocrypha.world.item.ModItems;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPacketListener.class)
public class ExtraReviveAnimationMixin {

    //    绕过对DeathProtection标签的限制实现不死图腾的跳出动画
    @Inject(method = "findTotem", at = @At(value = "HEAD"), cancellable = true)
    private static void apocrypha$getAnimation(Player player, CallbackInfoReturnable<ItemStack> cir) {
        int id = player.getData(ModAttachments.EXTRA_REVIVE_ANIMATION_ID);
        player.setData(ModAttachments.EXTRA_REVIVE_ANIMATION_ID, 0);
        switch (id) {
            case ExtraReviveAnimationId.HOLY_GRAIL:
                cir.setReturnValue(ModItems.HOLY_GRAIL.get().getDefaultInstance());
                return;
            case ExtraReviveAnimationId.SPIRTE:
                cir.setReturnValue(ModItems.SPIRTE.get().getDefaultInstance());
                return;
            default:
                return;
        }
    }
}
