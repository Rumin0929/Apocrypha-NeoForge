package com.rumin.apocrypha.client;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID, value = Dist.CLIENT)
public class HangedManRenderer {
    private static float currentRoll = 0.0F;

    @SubscribeEvent
    public static void onRenderPlayer(RenderPlayerEvent.Pre<?> event) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) return;
        Entity entity = level.getEntity(event.getRenderState().id);
        if (entity instanceof Player player && player.hasEffect(ApocryphaMobEffects.HANGED_MAN)) {
            event.getRenderState().isUpsideDown = true;
        }
    }

    @SubscribeEvent
    public static void onComputeCameraAngles(ViewportEvent.ComputeCameraAngles event) {
        if (!Minecraft.getInstance().options.getCameraType().isFirstPerson()) return;
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) return;

        float targetRoll = player.hasEffect(ApocryphaMobEffects.HANGED_MAN) ? 180.0F : 0.0F;
        currentRoll += (targetRoll - currentRoll) * 0.15F;
        if (Math.abs(targetRoll-currentRoll)<0.05F){
            currentRoll=targetRoll;
        }

        event.setRoll(event.getRoll()+currentRoll);
    }

    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        currentRoll = 0.0F;
    }
}
