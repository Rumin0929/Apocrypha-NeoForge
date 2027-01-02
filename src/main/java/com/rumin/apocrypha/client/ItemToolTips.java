package com.rumin.apocrypha.client;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.world.item.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.util.Map;

@EventBusSubscriber(modid = Apocrypha.MOD_ID, value = Dist.CLIENT)
public class ItemToolTips {
    private static Map<Item, String> tipKeys;

    private static Map<Item, String> getTipKeys() {
        if (tipKeys == null) {
            tipKeys = Map.ofEntries(
                    //战斗用品
                    Map.entry(ModItems.OOZING_SWORD.get(), "tooltip.apocrypha.oozing_sword"),
                    Map.entry(ModItems.SWORD_OF_SHECHEM.get(), "tooltip.apocrypha.sword_of_shechem"),
                    Map.entry(ModItems.WHITE_KEY.get(), "tooltip.apocrypha.white_key"),
                    Map.entry(ModItems.SODOM_FIRE_AND_BRIMSTONE.get(), "tooltip.apocrypha.sodom_fire_and_brimstone"),
                    Map.entry(ModItems.PRAYER.get(), "tooltip.apocrypha.prayer"),
                    Map.entry(ModItems.ECHO_STAFF.get(), "tooltip.apocrypha.echo_staff"),
                    Map.entry(ModItems.SHRIEK_HORN.get(), "tooltip.apocrypha.shriek_horn"),
                    Map.entry(ModItems.SEVERED_STRING_ECHO.get(), "tooltip.apocrypha.severed_string_echo"),
                    Map.entry(ModItems.CRACKED_ECHO.get(), "tooltip.apocrypha.cracked_echo"),

                    //食物与饮品
                    Map.entry(ModItems.OOZING_ROTTEN_FLESH.get(), "tooltip.apocrypha.oozing_rotten_flesh"),
                    Map.entry(ModItems.MAGIC_POWER_POTION.get(), "tooltip.apocrypha.magic_power_potion"),
                    Map.entry(ModItems.SPIRTE.get(), "tooltip.apocrypha.spirte"),

                    //塔罗
                    Map.entry(ModItems.FOOL_CARD.get(), "tooltip.apocrypha.fool_card"),
                    Map.entry(ModItems.MAGICIAN_CARD.get(), "tooltip.apocrypha.magician_card"),
                    Map.entry(ModItems.HIGH_PRIESTESS_CARD.get(), "tooltip.apocrypha.high_priestess_card"),
                    Map.entry(ModItems.EMPRESS_CARD.get(), "tooltip.apocrypha.empress_card"),
                    Map.entry(ModItems.HIEROPHANT_CARD.get(), "tooltip.apocrypha.hierophant_card"),
                    Map.entry(ModItems.LOVERS_CARD.get(), "tooltip.apocrypha.lovers_card"),
                    Map.entry(ModItems.CHARIOT_CARD.get(), "tooltip.apocrypha.chariot_card"),
                    Map.entry(ModItems.STRENGTH_CARD.get(), "tooltip.apocrypha.strength_card"),
                    Map.entry(ModItems.HERMIT_CARD.get(), "tooltip.apocrypha.hermit_card"),
                    Map.entry(ModItems.WHEEL_OF_FORTUNE_CARD.get(), "tooltip.apocrypha.wheel_of_fortune_card"),
                    Map.entry(ModItems.JUSTICE_CARD.get(), "tooltip.apocrypha.justice_card"),
                    Map.entry(ModItems.HANGED_MAN_CARD.get(), "tooltip.apocrypha.hanged_man_card"),
                    Map.entry(ModItems.DEATH_CARD.get(), "tooltip.apocrypha.death_card"),
                    Map.entry(ModItems.TEMPERANCE_CARD.get(), "tooltip.apocrypha.temperance_card"),
                    Map.entry(ModItems.DEVIL_CARD.get(), "tooltip.apocrypha.devil_card"),
                    Map.entry(ModItems.TOWER_CARD.get(), "tooltip.apocrypha.tower_card"),
                    Map.entry(ModItems.STAR_CARD.get(), "tooltip.apocrypha.star_card"),
                    Map.entry(ModItems.MOON_CARD.get(), "tooltip.apocrypha.moon_card"),
                    Map.entry(ModItems.SUN_CARD.get(), "tooltip.apocrypha.sun_card"),
                    Map.entry(ModItems.JUDGEMENT_CARD.get(), "tooltip.apocrypha.judgement_card"),
                    Map.entry(ModItems.CARD_WHEEL_OF_FORTUNE.get(), "tooltip.apocrypha.card_wheel_of_fortune"),
                    Map.entry(ModItems.CARD_MOON.get(), "tooltip.apocrypha.card_moon"),
                    Map.entry(ModItems.CARD_SUN.get(), "tooltip.apocrypha.card_sun"),

                    //神圣圣遗物
                    Map.entry(ModItems.WAFER.get(), "tooltip.apocrypha.wafer"),
                    Map.entry(ModItems.ETERNAL_HEART.get(), "tooltip.apocrypha.eternal_heart"),
                    Map.entry(ModItems.THORNS_CROWN.get(), "tooltip.apocrypha.thorns_crown"),
                    Map.entry(ModItems.MATINS.get(), "tooltip.apocrypha.matins"),
                    Map.entry(ModItems.RED_STEW.get(), "tooltip.apocrypha.red_stew"),
                    Map.entry(ModItems.HOLY_GRAIL.get(), "tooltip.apocrypha.holy_grail"),

                    //血族圣遗物
                    Map.entry(ModItems.BERSERK_BLOOD_RING.get(), "tooltip.apocrypha.berserk_blood_ring")
            );
        }
        return tipKeys;
    }

    @SubscribeEvent
    public static void onItemToolTip(ItemTooltipEvent event) {
        if (event.getEntity() == null) return;

        String tipKey = getTipKeys().get(event.getItemStack().getItem());
        if (tipKey == null) return;

        event.getToolTip().add(Component.translatable(tipKey).withStyle(ChatFormatting.LIGHT_PURPLE));
    }
}
