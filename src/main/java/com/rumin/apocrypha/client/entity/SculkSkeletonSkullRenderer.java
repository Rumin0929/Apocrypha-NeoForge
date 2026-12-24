package com.rumin.apocrypha.client.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.world.entity.monster.sculk.SculkSkeletonSkull;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.object.skull.SkullModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public class SculkSkeletonSkullRenderer extends EntityRenderer<SculkSkeletonSkull, SculkSkeletonSkullRenderState> {

    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "sculk_skeleton_skull"),
            "main"
    );

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "textures/entity/sculk_skeleton_skull.png");

    private final SkullModel model;

    public SculkSkeletonSkullRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new SkullModel(context.bakeLayer(LAYER));
    }

    public static LayerDefinition createSkullLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F),
                PartPose.ZERO);
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public SculkSkeletonSkullRenderState createRenderState() {
        return new SculkSkeletonSkullRenderState();
    }

    @Override
    public void extractRenderState(SculkSkeletonSkull entity, SculkSkeletonSkullRenderState state, float particleTicks) {
        super.extractRenderState(entity, state, particleTicks);
        state.modelState.animationPos = 0.0F;
        state.modelState.yRot = entity.getYRot(particleTicks);
        state.modelState.xRot = entity.getXRot(particleTicks);
    }

    @Override
    public void submit(SculkSkeletonSkullRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        collector.submitModel(this.model, state.modelState, poseStack, TEXTURE, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
        poseStack.popPose();
        super.submit(state, poseStack, collector, camera);
    }
}
