package com.rumin.apocrypha.world.item;

import com.rumin.apocrypha.tags.ModItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ToolMaterial;

public class ModToolMaterials {
    public static final ToolMaterial SILVER = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            320, 6.0F, 2.0F, 18,
            ModItemTags.SILVER_TOOL_MATERIALS);
}
