package com.rumin.apocrypha.client;

import com.rumin.apocrypha.Apocrypha;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SpiderRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class ShriekSpiderRenderer extends SpiderRenderer {
    public ShriekSpiderRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    public static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID,"textures/entity/shriek_spider.png");

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state){
        return TEXTURE;
    }
}
