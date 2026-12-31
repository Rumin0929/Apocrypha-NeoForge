package com.rumin.apocrypha.world.item.relic;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.attachment.ModAttachments;
import com.rumin.apocrypha.toolbox.util.ExtraReviveAnimationId;
import com.rumin.apocrypha.toolbox.util.RevivesManager;
import com.rumin.apocrypha.world.item.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public final class HolyGrailUsing {

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onUsing(LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        if (!event.getItem().getItem().equals(ModItems.HOLY_GRAIL.get())) return;

        RevivesManager.getExtraRevives(serverPlayer, 1);

        serverPlayer.setData(ModAttachments.EXTRA_REVIVE_ANIMATION_ID, ExtraReviveAnimationId.HOLY_GRAIL);
        serverPlayer.level().broadcastEntityEvent(serverPlayer, (byte) 35);
        serverPlayer.setData(ModAttachments.EXTRA_REVIVE_ANIMATION_ID, 0);

        serverPlayer.sendOverlayMessage(
                Component.translatable("message.apocrypha.holy_grail_revive")
                        .withStyle(ChatFormatting.GOLD));
    }
}
