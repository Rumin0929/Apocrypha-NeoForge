package com.rumin.apocrypha.tags;

import com.rumin.apocrypha.Apocrypha;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;

public class ModDamageTypeTags {
    public static TagKey<DamageType> GHOST_IMMUNE_TO = bind("ghost_immune_to");
    public static TagKey<DamageType> IS_HOSTILE = bind("is_hostile");
    public static TagKey<DamageType> IS_MELEE = bind("is_melee");
    public static TagKey<DamageType> IS_MAGIC = bind("is_magic");

    private static TagKey<DamageType> bind(String name) {
        return TagKey.create(Registries.DAMAGE_TYPE,
                Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, name));
    }
}
