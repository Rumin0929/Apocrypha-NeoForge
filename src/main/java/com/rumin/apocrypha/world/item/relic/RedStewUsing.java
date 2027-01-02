package com.rumin.apocrypha.world.item.relic;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.attachment.ModAttachments;
import com.rumin.apocrypha.tags.ModEffectTags;
import com.rumin.apocrypha.tags.ModItemTags;
import com.rumin.apocrypha.toolbox.util.IrremovableEffect;
import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import com.rumin.apocrypha.world.item.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public final class RedStewUsing {

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onUsing(LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        if (!event.getItem().is(ModItemTags.HOLY)) return;
        Identifier itemId = BuiltInRegistries.ITEM.getKey(event.getItem().getItem());
        Identifier redStewId = BuiltInRegistries.ITEM.getKey(ModItems.RED_STEW.get());
        if (!itemId.equals(redStewId)) return;

//        随机移除1~3个神圣标签圣遗物效果
        int removeCounts = serverPlayer.getRandom().nextInt(1, 4);
        List<MobEffectInstance> holyEffects = new ArrayList<>();
        for (MobEffectInstance instance : serverPlayer.getActiveEffects()) {
            if (instance.is(ApocryphaMobEffects.RED_STEW)) continue;
            if (instance.getEffect().is(ModEffectTags.HOLY)) {
                holyEffects.add(instance);
            }
        }
        int holyEffectCounts = holyEffects.size();
        if (holyEffectCounts < removeCounts) {
            removeCounts = holyEffectCounts;
        }

        while (removeCounts > 0) {
            int index = serverPlayer.getRandom().nextInt(holyEffects.size());
            MobEffectInstance instance = holyEffects.remove(index);
            IrremovableEffect.remove(serverPlayer, instance.getEffect());
            removeCounts--;
        }

//        玩家状态回满
        serverPlayer.heal(serverPlayer.getMaxHealth());
        serverPlayer.getFoodData().setFoodLevel(20);
        serverPlayer.getFoodData().setSaturation(20);

//        修正神圣值
        holyEffectCounts = 0;
        for (MobEffectInstance instance : serverPlayer.getActiveEffects()) {
            if (instance.getEffect().is(ModEffectTags.HOLY)) {
                holyEffectCounts++;
            }
        }
        serverPlayer.setData(ModAttachments.HOLY,holyEffectCounts);
    }
}
