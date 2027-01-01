package com.rumin.apocrypha.world.item.enchantment;

import com.rumin.apocrypha.Apocrypha;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;

public class ModEnchantments {
    public static final ResourceKey<Enchantment> FOOL_UPRIGHT =
            ResourceKey.create(Registries.ENCHANTMENT,
                    Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "fool_upright"));
    public static final ResourceKey<Enchantment> TOWER_UPRIGHT =
            ResourceKey.create(Registries.ENCHANTMENT,
                    Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "tower_upright"));

    public static int getFoolUprightLevel(Level level, ItemStack stack) {
        Holder<Enchantment> holder = level.registryAccess()
                .lookupOrThrow(Registries.ENCHANTMENT)
                .get(ModEnchantments.FOOL_UPRIGHT)
                .orElse(null);
        if (holder == null) return 0;
        return stack.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY).getLevel(holder);
    }

    public static int getTowerUprightLevel(Level level, ItemStack itemStack) {
        Holder<Enchantment> holder = level.registryAccess()
                .lookupOrThrow(Registries.ENCHANTMENT)
                .get(ModEnchantments.TOWER_UPRIGHT)
                .orElse(null);
        if (holder == null) return 0;
        return itemStack.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY).getLevel(holder);
    }

}
