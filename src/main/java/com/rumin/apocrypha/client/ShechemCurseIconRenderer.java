package com.rumin.apocrypha.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.attachment.ModAttachments;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLivingEvent;
import net.neoforged.neoforge.client.event.RenderNameTagEvent;
import org.joml.Matrix4f;

import java.awt.*;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

@EventBusSubscriber(modid = Apocrypha.MOD_ID, value = Dist.CLIENT)
public class ShechemCurseIconRenderer {
    public ShechemCurseIconRenderer() {
    }

    private static final Style ICON_STYLE = Style.EMPTY.withFont(
            new FontDescription.Resource(Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "shechem_icon"))
    );

    private static final FormattedCharSequence ICON =
            Component.literal("\uE000").withStyle(ICON_STYLE).getVisualOrderText();

    private static final Set<EntityRenderState> CURSED_STATES =
            Collections.newSetFromMap(new WeakHashMap<>());

    @SubscribeEvent
    public static void onCanRenderNameTag(RenderNameTagEvent.CanRender event) {
        Entity entity = event.getEntity();
        boolean isCursed = entity instanceof LivingEntity livingEntity
                && Boolean.TRUE.equals(livingEntity.getExistingDataOrNull(ModAttachments.SHECHEM_CURSED));
        if (isCursed) {
            CURSED_STATES.add(event.getEntityRenderState());
        } else {
            CURSED_STATES.remove(event.getEntityRenderState());
        }
    }

    @SubscribeEvent
    public static void onRenderLiving(RenderLivingEvent.Post event) {
        LivingEntityRenderState renderState = event.getRenderState();
        if (!CURSED_STATES.contains(renderState)) return;

        PoseStack poseStack = event.getPoseStack();
        poseStack.pushPose();
        poseStack.translate(0.0F, renderState.boundingBoxHeight + 0.5F, 0.0F);
        poseStack.mulPose(new Matrix4f().rotation(Minecraft.getInstance().gameRenderer.mainCamera().rotation()));
        poseStack.scale(0.025F, -0.025F, 0.025F);
        event.getSubmitNodeCollector().submitText(
                poseStack, -9.0F, 0.0F, ICON, false,
                Font.DisplayMode.NORMAL, renderState.lightCoords, -1, 0, 0
        );
        poseStack.popPose();
    }
}
