package com.rumin.apocrypha.world.item;

import com.mojang.serialization.Codec;
import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.world.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Apocrypha.MOD_ID);

    //原版创造模式物品栏

    //    建筑方块
    @SubscribeEvent
    public static void addCreative1(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModBlocks.SILVER_BLOCK);
        }
    }

    //    自然方块
    @SubscribeEvent
    public static void addCreative3(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(ModBlocks.SILVER_ORE);
            event.accept(ModBlocks.DEEPSLATE_SILVER_ORE);
            event.accept(ModBlocks.RAW_SILVER_BLOCK);
        }
    }

    //    工具与实用物品
    @SubscribeEvent
    public static void addCreative8(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.SILVER_SHOVEL);
            event.accept(ModItems.SILVER_PICKAXE);
            event.accept(ModItems.SILVER_AXE);
            event.accept(ModItems.SILVER_HOE);
        }
    }

    //    战斗用品
    @SubscribeEvent
    public static void addCreative9(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(ModItems.SILVER_SWORD);
            event.accept(ModItems.SILVER_HELMET);
            event.accept(ModItems.SILVER_CHESTPLATE);
            event.accept(ModItems.SILVER_LEGGINGS);
            event.accept(ModItems.SILVER_BOOTS);
            event.accept(ModItems.WHITE_KEY);
            event.accept(ModItems.SODOM_FIRE_AND_BRIMSTONE);
            event.accept(ModItems.PRAYER);
            event.accept(ModItems.ECHO_STAFF);
            event.accept(ModItems.SEVERED_STRING_ECHO);
            event.accept(ModItems.SHRIEK_HORN);
            event.accept(ModItems.SWORD_OF_SHECHEM);
            event.accept(ModItems.OOZING_SWORD);
            event.accept(ModItems.CRACKED_ECHO);
        }
    }

    //    食物与饮品
    @SubscribeEvent
    public static void addCreative10(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ModItems.OOZING_ROTTEN_FLESH);
            event.accept(ModItems.MAGIC_POWER_POTION);
            event.accept(ModItems.SPIRTE);
            event.accept(ModItems.SCULK_BOTTLE);
        }
    }

    //    原材料
    @SubscribeEvent
    public static void addCreative11(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.EMERALD_SHARD);
            event.accept(ModItems.RAW_SILVER);
            event.accept(ModItems.SILVER_INGOT);
            event.accept(ModItems.SONIC_STRING);
        }
    }

    //    刷怪蛋
    @SubscribeEvent
    public static void addCreative12(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(ModItems.BLOODSUCKING_ZOMBIE_SPAWN_EGG);
            event.accept(ModItems.SCULK_ZOMBIE_SPAWN_EGG);
            event.accept(ModItems.SCULK_SKELETON_SPAWN_EGG);
            event.accept(ModItems.ECHO_SPIDER_SPAWN_EGG);
            event.accept(ModItems.SHRIEK_SPIDER_SPAWN_EGG);
            event.accept(ModItems.FANG_SPIDER_SPAWN_EGG);
        }
    }


    //    模组创造模式物品栏

    //    塔罗物品栏
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAROT_TAB =
            CREATIVE_MODE_TABS.register("tarot_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup1.apocrypha"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)//不生效，但可以把COMBAT换成别的模组物品栏使其在该物品栏之前,格式参下
                    .icon(() -> new ItemStack(ModItems.FOOL_CARD.get()))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.FOOL_CARD);
                        output.accept(ModItems.MAGICIAN_CARD);
                        output.accept(ModItems.HIGH_PRIESTESS_CARD);
                        output.accept(ModItems.EMPRESS_CARD);
//                        output.accept(ModItems.EMPEROR_CARD);
                        output.accept(ModItems.HIEROPHANT_CARD);
                        output.accept(ModItems.LOVERS_CARD);
                        output.accept(ModItems.CHARIOT_CARD);
                        output.accept(ModItems.STRENGTH_CARD);
                        output.accept(ModItems.HERMIT_CARD);
                        output.accept(ModItems.WHEEL_OF_FORTUNE_CARD);
                        output.accept(ModItems.JUSTICE_CARD);
                        output.accept(ModItems.HANGED_MAN_CARD);
                        output.accept(ModItems.DEATH_CARD);
                        output.accept(ModItems.TEMPERANCE_CARD);
                        output.accept(ModItems.DEVIL_CARD);
                        output.accept(ModItems.TOWER_CARD);
                        output.accept(ModItems.STAR_CARD);
                        output.accept(ModItems.MOON_CARD);
                        output.accept(ModItems.SUN_CARD);
                        output.accept(ModItems.JUDGEMENT_CARD);
//                        output.accept(ModItems.WORLD_CARD);

                        output.accept(ModItems.CARD_WHEEL_OF_FORTUNE);
                        output.accept(ModItems.CARD_MOON);
                        output.accept(ModItems.CARD_SUN);


                    }).build());

    //    神圣圣遗物
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> HOLY_RELIC_TAB =
            CREATIVE_MODE_TABS.register("holy_relic_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup2.apocrypha"))
                    .withTabsBefore(TAROT_TAB.getId())
                    .icon(() -> new ItemStack(ModItems.WAFER.get()))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.WAFER);
                        output.accept(ModItems.ETERNAL_HEART);
                        output.accept(ModItems.THORNS_CROWN);
                        output.accept(ModItems.MATINS);
                        output.accept(ModItems.RED_STEW);
                        output.accept(ModItems.HOLY_GRAIL);

                    }).build());

    //    血族圣遗物
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> VAMPIRE_RELIC_TAB =
            CREATIVE_MODE_TABS.register("vampire_relic_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup3.apocrypha"))
                    .withTabsBefore(HOLY_RELIC_TAB.getId())
                    .icon(() -> new ItemStack(ModItems.BERSERK_BLOOD_RING.get()))
                    .displayItems(((itemDisplayParameters, output) -> {
                        output.accept(ModItems.BERSERK_BLOOD_RING);

                    })).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
