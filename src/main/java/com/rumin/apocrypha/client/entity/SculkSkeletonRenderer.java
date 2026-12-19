package com.rumin.apocrypha.client.entity;

import com.rumin.apocrypha.Apocrypha;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SkeletonRenderer;
import net.minecraft.client.renderer.entity.state.SkeletonRenderState;
import net.minecraft.resources.Identifier;

public class SculkSkeletonRenderer extends SkeletonRenderer {
    public SculkSkeletonRenderer(EntityRendererProvider.Context context) {
        super(context);
    }
    public static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID,"textures/entity/sculk_skeleton.png");

    @Override
    public Identifier getTextureLocation(SkeletonRenderState state){
        return TEXTURE;
    }
}
