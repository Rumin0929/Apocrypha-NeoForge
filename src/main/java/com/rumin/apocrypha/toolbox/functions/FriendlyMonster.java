package com.rumin.apocrypha.toolbox.functions;

import com.rumin.apocrypha.Apocrypha;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class FriendlyMonster {
    private static final float PLAY_SOUND_CHANCE = 0.1F;
    private static final String PREFIX = "apocrypha:lovers_card_";

    public static String getTargetClass(ServerPlayer serverPlayer) {
        for (String tag : serverPlayer.entityTags()) {
            if (tag.startsWith(PREFIX)) {
                try {
                    return tag.substring(PREFIX.length());
                } catch (NumberFormatException e) {
                    return null;
                }
            }
        }
        return null;
    }

    @SubscribeEvent
    public static void onLivingChangeTarget(LivingChangeTargetEvent event) {
        if (event.getEntity().level().isClientSide()) return;
        if (!(event.getNewAboutToBeSetTarget() instanceof ServerPlayer serverPlayer)) return;

        String targetClass = getTargetClass(serverPlayer);
        if (targetClass == null) return;
        if (!event.getEntity().getClass().getSimpleName().equals(targetClass)) return;
        event.setNewAboutToBeSetTarget(null);


        if (event.getEntity().getRandom().nextFloat() > PLAY_SOUND_CHANCE) return;
        event.getEntity().level().playSound(
                null, event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(),
                SoundEvents.AXOLOTL_IDLE_AIR, SoundSource.HOSTILE, 1.0F, 1.0F
        );
    }

    public static void deathClearTag(ServerPlayer serverPlayer) {
        serverPlayer.entityTags().removeIf(tag -> tag.startsWith(PREFIX));
    }
}
