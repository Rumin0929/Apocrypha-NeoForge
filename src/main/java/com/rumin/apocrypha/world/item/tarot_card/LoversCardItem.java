package com.rumin.apocrypha.world.item.tarot_card;

import com.rumin.apocrypha.tags.ModEntityTypeTags;
import com.rumin.apocrypha.toolbox.functions.LookedAtMob;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class LoversCardItem extends Item {
    public LoversCardItem(Properties properties) {
        super(properties);
    }

    private static final String PREFIX = "apocrypha:lovers_card_";

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        InteractionResult result = super.use(level, player, hand);

        if (!level.isClientSide()) {
            if (player instanceof ServerPlayer serverPlayer) {
                LookedAtMob lookedAtMob = LookedAtMob.LOVERS_CARD;
                Mob targetMob = lookedAtMob.findMob(serverPlayer);
                if (targetMob != null && !targetMob.is(ModEntityTypeTags.IMMUNE_TO_LOVERS_CARD)) {
                    String targetClass = targetMob.getClass().getSimpleName();
                    serverPlayer.entityTags().removeIf(tag -> tag.startsWith(PREFIX));
                    serverPlayer.addTag(PREFIX + targetClass);
                    level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, SoundSource.PLAYERS, 1.0F, 1.0F);
                }
            }
        }

        return result;
    }
}
