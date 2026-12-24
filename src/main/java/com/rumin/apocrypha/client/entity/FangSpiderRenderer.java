package com.rumin.apocrypha.client.entity;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.world.entity.monster.sculk.sculk_spiders.fang_spider.FangSpider;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SpiderRenderer;
import net.minecraft.client.renderer.entity.layers.SpiderEyesLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class FangSpiderRenderer extends SpiderRenderer<FangSpider> {
    public static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "textures/entity/fang_spider.png");

    public FangSpiderRenderer(EntityRendererProvider.Context context) {
        super(context);

        this.layers.removeIf(layer -> layer instanceof SpiderEyesLayer<?>);
        this.addLayer(new FangSpiderEyesLayer(this));
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
