package com.rumin.apocrypha.world.item.tarot_card;

import com.rumin.apocrypha.world.entity.monster.MinionVex;
import com.rumin.apocrypha.world.entity.ModEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class DevilCardItem extends Item {
    public DevilCardItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        InteractionResult result = super.use(level, player, hand);

        if (!level.isClientSide()) {
            if (level instanceof ServerLevel serverLevel) {
                for (int index = 0; index < 2; index++) {
                    MinionVex vex = ModEntities.MINION_VEX.get().create(serverLevel, EntitySpawnReason.MOB_SUMMONED);
                    if (vex == null) continue;
                    double offset = index == 0 ? -0.8 : 0.8;
                    vex.snapTo(player.getX() + offset, player.getY() + 2.8, player.getZ(), 0.0F, 0.0F);
                    vex.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(vex.blockPosition()), EntitySpawnReason.MOB_SUMMONED, null);
                    vex.setSummoner(player);
                    vex.setLimitedLife(20 * (60 + serverLevel.getRandom().nextInt(60)));
                    serverLevel.addFreshEntity(vex);
                }
                level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.EVOKER_PREPARE_SUMMON, SoundSource.PLAYERS, 1.0F, 1.0F);
            }
        }

        return result;
    }
}
