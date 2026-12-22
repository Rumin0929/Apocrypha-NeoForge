package com.rumin.apocrypha.item.tarot_card;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TowerCardItem extends Item {
    public TowerCardItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        InteractionResult result = super.use(level, player, hand);

        if (!level.isClientSide()) {
            MinecraftServer server = level.getServer();
            if (server != null) {
                server.setWeatherParameters(0, 999999999, true, true);
            }
            if (level instanceof ServerLevel serverLevel) {
                for (int i = 0; i <= player.getRandom().nextInt(1, 5); i++) {
                    LightningBolt lightningBolt = EntityTypes.LIGHTNING_BOLT.create(serverLevel, EntitySpawnReason.MOB_SUMMONED);
                    if (lightningBolt == null) continue;
                    lightningBolt.snapTo(player.getX() + player.getRandom().nextInt(-5, 6), player.getY(), player.getZ() + player.getRandom().nextInt(-5, 6), 0.0F, 0.0F);
                    serverLevel.addFreshEntity(lightningBolt);
                }
            }
        }
        return result;
    }
}
