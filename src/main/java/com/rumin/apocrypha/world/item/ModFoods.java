package com.rumin.apocrypha.world.item;

import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    public static final FoodProperties OOZING_ROTTEN_FLESH =
            new FoodProperties.Builder().nutrition(4).saturationModifier(0.1F).build();
    public static final FoodProperties SPIRTE =
            new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).alwaysEdible().build();
}
