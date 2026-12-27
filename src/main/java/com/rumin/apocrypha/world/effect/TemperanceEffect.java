package com.rumin.apocrypha.world.effect;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.attachment.ModAttachments;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.Objects;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class TemperanceEffect extends MobEffect {
    public TemperanceEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @SubscribeEvent
    public static void cumulateBonus(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        if (!serverPlayer.hasEffect(ApocryphaMobEffects.TEMPERANCE)) return;

        long hungerTicks = serverPlayer.getData(ModAttachments.TEMPERANCE_TICKS);
        Objects.requireNonNull(serverPlayer.getAttribute(Attributes.ATTACK_DAMAGE))
                .addOrUpdateTransientModifier(new AttributeModifier(
                        Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.temperance"),
                        Math.min(hungerTicks * 0.003, 8), AttributeModifier.Operation.ADD_VALUE
                ));
        Objects.requireNonNull(serverPlayer.getAttribute(Attributes.BLOCK_BREAK_SPEED))
                .addOrUpdateTransientModifier(new AttributeModifier(
                        Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.temperance"),
                        Math.min(hungerTicks * 0.0001, 0.2), AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                ));
        serverPlayer.setData(ModAttachments.TEMPERANCE_TICKS, hungerTicks + 1);
    }

    public static void clearData(ServerPlayer serverPlayer) {
        Objects.requireNonNull(serverPlayer.getAttribute(Attributes.ATTACK_DAMAGE))
                .removeModifier(Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.temperance"));
        Objects.requireNonNull(serverPlayer.getAttribute(Attributes.BLOCK_BREAK_SPEED))
                .removeModifier(Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.temperance"));
        serverPlayer.setData(ModAttachments.TEMPERANCE_TICKS, 0L);
    }

    @SubscribeEvent
    public static void noEat(LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        if (!event.getItem().has(DataComponents.FOOD)) return;
        serverPlayer.removeEffect(ApocryphaMobEffects.TEMPERANCE);
    }

    @SubscribeEvent
    public static void loseEffect(MobEffectEvent.Expired event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        MobEffectInstance instance = event.getEffectInstance();
        if (instance == null) return;
        if (instance.getEffect().value() != ApocryphaMobEffects.TEMPERANCE.get()) return;
        TemperanceEffect.clearData(serverPlayer);
    }

    @SubscribeEvent
    public static void removeEffect(MobEffectEvent.Remove event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        MobEffectInstance instance = event.getEffectInstance();
        if (instance == null) return;
        if (instance.getEffect().value() != ApocryphaMobEffects.TEMPERANCE.get()) return;
        TemperanceEffect.clearData(serverPlayer);
    }
}
