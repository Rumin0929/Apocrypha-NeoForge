package com.rumin.apocrypha.item.relic;

import com.rumin.apocrypha.effect.ApocryphaMobEffects;
import com.rumin.apocrypha.tag.ModEffectTags;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class BerserkBloodRingItem extends Item {
    public BerserkBloodRingItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        InteractionResult result = super.use(level, player, hand);

        if (!level.isClientSide()) {
            if (player instanceof ServerPlayer serverPlayer) {

                for (MobEffectInstance instance : serverPlayer.getActiveEffects()) {
                    if (instance.getEffect().is(ModEffectTags.RELIC) && !instance.getEffect().is(ModEffectTags.VAMPIRE)) {
                        LightningBolt lightningBolt = EntityTypes.LIGHTNING_BOLT.create(level, EntitySpawnReason.MOB_SUMMONED);
                        if (lightningBolt == null) return result;
                        lightningBolt.snapTo(player.getX(), player.getY(), player.getZ(), 0.0F, 0.0F);
                        level.addFreshEntity(lightningBolt);
                        return result;
                    }
                }

                serverPlayer.addEffect(new MobEffectInstance(ApocryphaMobEffects.BERSERK_BLOOD_RING, -1, 0, false, false, false));
                return result;
            }
        }
        return result;
    }
}
