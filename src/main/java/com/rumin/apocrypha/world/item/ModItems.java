package com.rumin.apocrypha.world.item;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.expansion.ModEnumParams;
import com.rumin.apocrypha.tags.ModItemTags;
import com.rumin.apocrypha.world.entity.ModEntities;
import com.rumin.apocrypha.world.item.food_and_drinks.SpirteItem;
import com.rumin.apocrypha.world.item.magic_item.*;
import com.rumin.apocrypha.world.item.projectile.CrackedEchoItem;
import com.rumin.apocrypha.world.item.tarot_card.*;
import com.rumin.apocrypha.world.item.weapon.OozingSwordItem;
import com.rumin.apocrypha.world.item.weapon.SwordOfShechemItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.UseEffects;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Apocrypha.MOD_ID);

    //    工具与实用物品
    public static final DeferredItem<Item> SILVER_PICKAXE = ITEMS.registerItem("silver_pickaxe",
            p -> new Item(p.pickaxe(ModToolMaterials.SILVER, 1.0F, -2.8F)));
    public static final DeferredItem<Item> SILVER_SHOVEL = ITEMS.registerItem("silver_shovel",
            p -> new Item(p.shovel(ModToolMaterials.SILVER, 1.5F, -3.0F)));
    public static final DeferredItem<Item> SILVER_AXE = ITEMS.registerItem("silver_axe",
            p -> new Item(p.axe(ModToolMaterials.SILVER, 6.0F, -3.1F)));
    public static final DeferredItem<Item> SILVER_HOE = ITEMS.registerItem("silver_hoe",
            p -> new Item(p.hoe(ModToolMaterials.SILVER, -2.0F, -1.0F)));


    //    战斗用品
    public static final DeferredItem<Item> SILVER_SWORD = ITEMS.registerItem("silver_sword",
            p -> new Item(p.sword(ModToolMaterials.SILVER, 3.0F, -2.4F)));
    public static final DeferredItem<Item> OOZING_SWORD = ITEMS.registerItem("oozing_sword",
            p -> new OozingSwordItem(p.sword(ToolMaterial.IRON, 3.0F, -2.4F)));
    public static final DeferredItem<Item> SWORD_OF_SHECHEM = ITEMS.registerItem("sword_of_shechem",
            p -> new SwordOfShechemItem(p.sword(ToolMaterial.NETHERITE, 2.0F, -2.4F)));
    public static final DeferredItem<Item> SILVER_HELMET = ITEMS.registerItem("silver_helmet",
            p -> new Item(p.humanoidArmor(ModArmorMaterials.SILVER, ArmorType.HELMET)));
    public static final DeferredItem<Item> SILVER_CHESTPLATE = ITEMS.registerItem("silver_chestplate",
            p -> new Item(p.humanoidArmor(ModArmorMaterials.SILVER, ArmorType.CHESTPLATE)));
    public static final DeferredItem<Item> SILVER_LEGGINGS = ITEMS.registerItem("silver_leggings",
            p -> new Item(p.humanoidArmor(ModArmorMaterials.SILVER, ArmorType.LEGGINGS)));
    public static final DeferredItem<Item> SILVER_BOOTS = ITEMS.registerItem("silver_boots",
            p -> new Item(p.humanoidArmor(ModArmorMaterials.SILVER, ArmorType.BOOTS)));
    public static final DeferredItem<Item> WHITE_KEY = ITEMS.registerSimpleItem("white_key",
            () -> new Item.Properties().component(DataComponents.CONSUMABLE, ModConsumables.WHITE_KEY).useCooldown(5.0F));
    public static final DeferredItem<Item> SODOM_FIRE_AND_BRIMSTONE = ITEMS.registerItem("sodom_fire_and_brimstone",
            SodomFireAndBrimstoneItem::new,
            props -> props.stacksTo(1));
    public static final DeferredItem<Item> PRAYER = ITEMS.registerItem("prayer",
            PrayerItem::new,
            props -> props.stacksTo(1).component(DataComponents.USE_EFFECTS, new UseEffects(false, true, 1.0F)));
    public static final DeferredItem<Item> ECHO_STAFF = ITEMS.registerItem("echo_staff",
            EchoStaffItem::new,
            props -> props.durability(350)
                    .repairable(ModItemTags.SCULK_REPAIR_MATERIALS));
    public static final DeferredItem<Item> SHRIEK_HORN = ITEMS.registerItem("shriek_horn",
            ShriekHornItem::new,
            props -> props.durability(350)
                    .repairable(ModItemTags.SCULK_REPAIR_MATERIALS)
                    .useCooldown(2.0F));
    public static final DeferredItem<Item> SEVERED_STRING_ECHO = ITEMS.registerItem("severed_string_echo",
            SeveredStringEchoItem::new,
            props -> props.durability(470)
                    .repairable(ModItemTags.SCULK_REPAIR_MATERIALS)
                    .component(DataComponents.USE_EFFECTS, new UseEffects(false, true, 0.5F))
                    .useCooldown(0.4F));
    public static final DeferredItem<Item> CRACKED_ECHO = ITEMS.registerItem("cracked_echo",
            CrackedEchoItem::new,
            props -> props.stacksTo(64).useCooldown(1.0F));

    //    食物与饮品
    public static final DeferredItem<Item> OOZING_ROTTEN_FLESH = ITEMS.registerSimpleItem("oozing_rotten_flesh",
            () -> new Item.Properties().component(DataComponents.CONSUMABLE, ModConsumables.OOZING_ROTTEN_FLESH)
                    .component(DataComponents.FOOD, ModFoods.OOZING_ROTTEN_FLESH));
    public static final DeferredItem<Item> MAGIC_POWER_POTION = ITEMS.registerSimpleItem("magic_power_potion",
            () -> new Item.Properties().component(DataComponents.CONSUMABLE, ModConsumables.MAGIC_POWER_POTION));
    public static final DeferredItem<Item> SPIRTE = ITEMS.registerItem("spirte",
            SpirteItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.SPIRTE).component(DataComponents.FOOD, ModFoods.SPIRTE));
    public static final DeferredItem<Item> SCULK_BOTTLE = ITEMS.registerSimpleItem("sculk_bottle",
            () -> new Item.Properties().component(DataComponents.CONSUMABLE, ModConsumables.SCULK_BOTTLE));

    //    原材料
    public static final DeferredItem<Item> RAW_SILVER = ITEMS.registerSimpleItem("raw_silver");
    public static final DeferredItem<Item> SILVER_INGOT = ITEMS.registerSimpleItem("silver_ingot");
    public static final DeferredItem<Item> EMERALD_SHARD = ITEMS.registerSimpleItem("emerald_shard");
    public static final DeferredItem<Item> SONIC_STRING = ITEMS.registerSimpleItem("sonic_string");

    //    刷怪蛋
    public static final DeferredItem<Item> BLOODSUCKING_ZOMBIE_SPAWN_EGG = ITEMS.registerItem("bloodsucking_zombie_spawn_egg",
            p -> new SpawnEggItem(p.spawns(ModEntities.BLOODSUCKING_ZOMBIE.get())));
    public static final DeferredItem<Item> SCULK_ZOMBIE_SPAWN_EGG = ITEMS.registerItem("sculk_zombie_spawn_egg",
            p -> new SpawnEggItem(p.spawns(ModEntities.SCULK_ZOMBIE.get())));
    public static final DeferredItem<Item> SCULK_SKELETON_SPAWN_EGG = ITEMS.registerItem("sculk_skeleton_spawn_egg",
            p -> new SpawnEggItem(p.spawns(ModEntities.SCULK_SKELETON.get())));
    public static final DeferredItem<Item> ECHO_SPIDER_SPAWN_EGG = ITEMS.registerItem("echo_spider_spawn_egg",
            p -> new SpawnEggItem(p.spawns(ModEntities.ECHO_SPIDER.get())));
    public static final DeferredItem<Item> SHRIEK_SPIDER_SPAWN_EGG = ITEMS.registerItem("shriek_spider_spawn_egg",
            p -> new SpawnEggItem(p.spawns(ModEntities.SHRIEK_SPIDER.get())));
    public static final DeferredItem<Item> FANG_SPIDER_SPAWN_EGG = ITEMS.registerItem("fang_spider_spawn_egg",
            p -> new SpawnEggItem(p.spawns(ModEntities.FANG_SPIDER.get())));

    //    塔罗
    public static final DeferredItem<Item> FOOL_CARD = ITEMS.registerItem("tarot/fool_card",
            FoolCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.FOOL_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> MAGICIAN_CARD = ITEMS.registerItem("tarot/magician_card",
            MagicianCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> HIGH_PRIESTESS_CARD = ITEMS.registerItem("tarot/high_priestess_card",
            HighPriestessCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.HIGH_PRIESTESS_CARD).useCooldown(3.0F));
    public static final DeferredItem<Item> EMPRESS_CARD = ITEMS.registerItem("tarot/empress_card",
            EmpressCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> EMPEROR_CARD = ITEMS.registerSimpleItem("tarot/emperor_card");
    public static final DeferredItem<Item> HIEROPHANT_CARD = ITEMS.registerItem("tarot/hierophant_card",
            HierophantCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(8.0F));
    public static final DeferredItem<Item> LOVERS_CARD = ITEMS.registerItem("tarot/lovers_card",
            LoversCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> CHARIOT_CARD = ITEMS.registerSimpleItem("tarot/chariot_card",
            () -> new Item.Properties().component(DataComponents.CONSUMABLE, ModConsumables.CHARIOT_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> STRENGTH_CARD = ITEMS.registerSimpleItem("tarot/strength_card",
            () -> new Item.Properties().component(DataComponents.CONSUMABLE, ModConsumables.STRENGTH_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> HERMIT_CARD = ITEMS.registerItem("tarot/hermit_card",
            HermitCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(5.0F));
    public static final DeferredItem<Item> WHEEL_OF_FORTUNE_CARD = ITEMS.registerItem("tarot/wheel_of_fortune_card",
            WheelOfFortuneCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.WHEEL_OF_FORTUNE_CARD).useCooldown(60.0F));
    public static final DeferredItem<Item> JUSTICE_CARD = ITEMS.registerItem("tarot/justice_card",
            JusticeCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> HANGED_MAN_CARD = ITEMS.registerSimpleItem("tarot/hanged_man_card",
            () -> new Item.Properties().component(DataComponents.CONSUMABLE, ModConsumables.HANGED_MAN_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> DEATH_CARD = ITEMS.registerItem("tarot/death_card",
            DeathCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.DEATH_CARD).useCooldown(5.0F));
    public static final DeferredItem<Item> TEMPERANCE_CARD = ITEMS.registerItem("tarot/temperance_card",
            TemperanceCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> DEVIL_CARD = ITEMS.registerItem("tarot/devil_card",
            DevilCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> TOWER_CARD = ITEMS.registerItem("tarot/tower_card",
            TowerCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> STAR_CARD = ITEMS.registerItem("tarot/star_card",
            StarCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(3.0F));
    public static final DeferredItem<Item> MOON_CARD = ITEMS.registerItem("tarot/moon_card",
            MoonCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> SUN_CARD = ITEMS.registerItem("tarot/sun_card",
            SunCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> JUDGEMENT_CARD = ITEMS.registerItem("tarot/judgement_card",
            JudgementCardItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> WORLD_CARD = ITEMS.registerSimpleItem("tarot/world_card");
    public static final DeferredItem<Item> CARD_WHEEL_OF_FORTUNE = ITEMS.registerItem("tarot/card_wheel_of_fortune",
            CardWheelOfFortuneItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(60.0F));
    public static final DeferredItem<Item> CARD_MOON = ITEMS.registerItem("tarot/card_moon",
            CardMoonItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(1.0F));
    public static final DeferredItem<Item> CARD_SUN = ITEMS.registerItem("tarot/card_sun",
            CardSunItem::new,
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.TAROT_CARD).useCooldown(1.0F));


    //    神圣圣遗物
    public static final DeferredItem<Item> WAFER = ITEMS.registerSimpleItem("wafer",
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.RELIC)
                    .useCooldown(3.0F)
                    .rarity(ModEnumParams.LEGENDARY.getValue()));
    public static final DeferredItem<Item> ETERNAL_HEART = ITEMS.registerSimpleItem("eternal_heart",
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.RELIC)
                    .useCooldown(3.0F)
                    .rarity(Rarity.RARE));
    public static final DeferredItem<Item> THORNS_CROWN = ITEMS.registerSimpleItem("thorns_crown",
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.RELIC)
                    .useCooldown(3.0F)
                    .rarity(Rarity.RARE));
    public static final DeferredItem<Item> MATINS = ITEMS.registerSimpleItem("matins",
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.RELIC)
                    .useCooldown(3.0F)
                    .rarity(Rarity.UNCOMMON));
    public static final DeferredItem<Item> RED_STEW = ITEMS.registerSimpleItem("red_stew",
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.RELIC)
                    .useCooldown(3.0F)
                    .rarity(Rarity.EPIC));
    public static final DeferredItem<Item> HOLY_GRAIL = ITEMS.registerSimpleItem("holy_grail",
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.RELIC)
                    .useCooldown(3.0F)
                    .rarity(Rarity.EPIC));


    //    血族圣遗物
    public static final DeferredItem<Item> BERSERK_BLOOD_RING = ITEMS.registerSimpleItem("berserk_blood_ring",
            props -> props.component(DataComponents.CONSUMABLE, ModConsumables.RELIC)
                    .useCooldown(3.0F)
                    .rarity(Rarity.RARE));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        Apocrypha.LOGGER.info("Registering Mod Items for " + Apocrypha.MOD_ID);
    }
}
