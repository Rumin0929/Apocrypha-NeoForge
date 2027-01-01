package com.rumin.apocrypha.world.item.enchantment;

import com.rumin.apocrypha.Apocrypha;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class TowerUpright {
    private static final double EXPLODE_CHANCE = 0.15;

    @SubscribeEvent
    public static void onHurt(LivingDamageEvent.Post event) {
        LivingEntity livingEntity = event.getEntity();
        if (livingEntity.getRandom().nextFloat() > EXPLODE_CHANCE) return;
        if (!(livingEntity.level() instanceof ServerLevel serverLevel)) return;

        int totalLevel = 0;
        for (EquipmentSlot slot : new EquipmentSlot[]{
                EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
        }) {
            ItemStack itemStack = livingEntity.getItemBySlot(slot);
            if (itemStack.isEmpty()) continue;

            totalLevel += ModEnchantments.getTowerUprightLevel(serverLevel, itemStack);
        }
        if (totalLevel == 0) return;

        float radius = 2 + totalLevel;
        serverLevel.explode(livingEntity,
                livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(),
                radius, Level.ExplosionInteraction.MOB);
    }
}
