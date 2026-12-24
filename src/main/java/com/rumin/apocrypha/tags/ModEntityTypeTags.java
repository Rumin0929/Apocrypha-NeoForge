package com.rumin.apocrypha.tags;

import com.rumin.apocrypha.Apocrypha;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public class ModEntityTypeTags {
    public static TagKey<EntityType<?>> IMMUNE_TO_LOVERS_CARD =bind("immune_to_lovers_card");
    public static TagKey<EntityType<?>> VAMPIRE =bind("vampire");
    public static TagKey<EntityType<?>> SCULK_SPIDERS =bind("sculk_spiders");


    private static TagKey<EntityType<?>> bind(String name) {
        return TagKey.create(Registries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID,name));
    }
}
