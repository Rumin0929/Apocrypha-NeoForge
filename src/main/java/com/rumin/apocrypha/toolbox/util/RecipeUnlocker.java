package com.rumin.apocrypha.toolbox.util;

import com.rumin.apocrypha.Apocrypha;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class RecipeUnlocker {


    @SubscribeEvent
    public static void unlockAll(PlayerEvent.PlayerLoggedInEvent event){
        ServerPlayer serverPlayer = event.getEntity();
        serverPlayer.awardRecipes(serverPlayer.level().getServer().getRecipeManager().getRecipes());
    }
}
