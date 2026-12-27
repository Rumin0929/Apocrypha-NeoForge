package com.rumin.apocrypha.world.item.tarot_card;

import com.rumin.apocrypha.attachment.ModAttachments;
import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class TemperanceCardItem extends Item {
    public TemperanceCardItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        InteractionResult result = super.use(level, player, hand);

        if (!level.isClientSide()) {
            if (player instanceof ServerPlayer serverPlayer) {
                serverPlayer.setData(ModAttachments.TEMPERANCE_TICKS, 0L);
                serverPlayer.addEffect(new MobEffectInstance(ApocryphaMobEffects.TEMPERANCE, -1, 0));
            }
        }

        return result;
    }
}
