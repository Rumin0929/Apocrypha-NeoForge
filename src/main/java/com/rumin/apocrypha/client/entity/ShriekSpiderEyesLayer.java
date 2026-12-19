package com.rumin.apocrypha.client.entity;

import com.rumin.apocrypha.Apocrypha;
import net.minecraft.client.model.monster.spider.SpiderModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

public class ShriekSpiderEyesLayer extends EyesLayer<LivingEntityRenderState, SpiderModel> {
    private static final Identifier EYES_TEXTURE =
            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "textures/entity/shriek_spider_eyes.png");

    private static final RenderType EYES_RENDER_TYPE = RenderTypes.eyes(EYES_TEXTURE);

    public ShriekSpiderEyesLayer(RenderLayerParent<LivingEntityRenderState, SpiderModel> parent) {
        super(parent);
    }

    @Override
    public RenderType renderType() {
        return EYES_RENDER_TYPE;
    }
}
