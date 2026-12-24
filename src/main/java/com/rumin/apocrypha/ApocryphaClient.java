package com.rumin.apocrypha;

import com.rumin.apocrypha.client.entity.*;
import com.rumin.apocrypha.world.entity.ModEntities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.entity.VexRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = Apocrypha.MOD_ID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = Apocrypha.MOD_ID, value = Dist.CLIENT)
public class ApocryphaClient {
    private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS =
            DependentDeferredRegister.createEntityRenderers(Apocrypha.MOD_ID);

    static {
        ENTITY_RENDERERS.registerRenderer(ModEntities.BLOODSUCKING_ZOMBIE, BloodsuckingZombieRenderer::new);
        ENTITY_RENDERERS.registerRenderer(ModEntities.MINION_VEX, VexRenderer::new);
        ENTITY_RENDERERS.registerRenderer(ModEntities.SCULK_ZOMBIE, SculkZombieRenderer::new);
        ENTITY_RENDERERS.registerRenderer(ModEntities.SCULK_SKELETON, SculkSkeletonRenderer::new);
        ENTITY_RENDERERS.registerRenderer(ModEntities.ECHO_SPIDER, EchoSpiderRenderer::new);
        ENTITY_RENDERERS.registerRenderer(ModEntities.SHRIEK_SPIDER, ShriekSpiderRenderer::new);
        ENTITY_RENDERERS.registerRenderer(ModEntities.FANG_SPIDER, FangSpiderRenderer::new);
        ENTITY_RENDERERS.registerRenderer(ModEntities.SCULK_SKELETON_SKULL, SculkSkeletonSkullRenderer::new);

        ENTITY_RENDERERS.registerRenderer(ModEntities.THROWN_CRACKED_ECHO, ThrownItemRenderer::new);
    }

    public ApocryphaClient(IEventBus modEventBus, ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        ENTITY_RENDERERS.register(modEventBus);
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(SculkSkeletonSkullRenderer.LAYER,
                SculkSkeletonSkullRenderer::createSkullLayer);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        Apocrypha.LOGGER.info("HELLO FROM CLIENT SETUP");
        Apocrypha.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }
}
