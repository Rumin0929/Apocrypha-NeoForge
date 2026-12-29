package com.rumin.apocrypha.expansion.mixin;

import com.rumin.apocrypha.toolbox.listener.DeathListener;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class)
public class CanRespawnOrNotMixin {
//    复活次数耗尽时拒绝重生请求

    @Shadow
    public ServerPlayer player;

    @Inject(
            method = "handleClientCommand",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/network/protocol/PacketUtils;" +
                            "ensureRunningOnSameThread" +
                            "(Lnet/minecraft/network/protocol/Packet;" +
                            "Lnet/minecraft/network/PacketListener;" +
                            "Lnet/minecraft/server/level/ServerLevel;)V",
                    shift = At.Shift.AFTER),
            cancellable = true
    )
    private void apocrypha$refuseRespawn(ServerboundClientCommandPacket packet, CallbackInfo ci) {
        if (packet.getAction() != ServerboundClientCommandPacket.Action.PERFORM_RESPAWN) return;
        if (this.player.wonGame) return;
        if (this.player.getHealth() > 0.0F) return;

        if (DeathListener.isRevivesExceedLimit(player)){
            this.player.sendSystemMessage(Component.literal("复活次数已用尽"));
            ci.cancel();
        }
    }
}
