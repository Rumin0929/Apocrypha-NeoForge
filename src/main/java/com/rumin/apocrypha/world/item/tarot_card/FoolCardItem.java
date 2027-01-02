package com.rumin.apocrypha.world.item.tarot_card;

import com.rumin.apocrypha.attachment.ModAttachments;
import com.rumin.apocrypha.toolbox.util.IrremovableEffect;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.TeleportTransition;

import java.util.Objects;

public class FoolCardItem extends Item {
    public FoolCardItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        InteractionResult result = super.use(level, player, hand);

        if (!level.isClientSide()) {
            if (player instanceof ServerPlayer serverPlayer) {
                serverPlayer.setRespawnPosition(null, false);//删除个人重生点
                Objects.requireNonNull(serverPlayer.getAttribute(Attributes.MAX_HEALTH)).setBaseValue(20.0F);//将血量上限设为20
                serverPlayer.setHealth(20);//将血量设为20
                serverPlayer.getFoodData().setFoodLevel(20);//将饥饿值设为20
                serverPlayer.getFoodData().setSaturation(5.0F);//将饱和度设为5
                serverPlayer.setExperiencePoints(0);//归零经验值
                serverPlayer.setExperienceLevels(0);//归零经验等级

                IrremovableEffect.removeAll(serverPlayer);//清除所有状态效果，无论正常情况下能否移除
                serverPlayer.setData(ModAttachments.DOOM_TIME, 0L);//清除可能的死亡诅咒标记
                serverPlayer.setData(ModAttachments.TELEPORT_INVULNERABILITY, false);//清除可能的传送无敌标记
                serverPlayer.setData(ModAttachments.REVIVES, 0);//恢复剩余复活次数

                //圣遗物计数都恢复0
                serverPlayer.setData(ModAttachments.HOLY, 0);
                serverPlayer.setData(ModAttachments.VAMPIRE, 0);

                serverPlayer.teleport(TeleportTransition.createDefault(serverPlayer, TeleportTransition.DO_NOTHING));//传送回世界出生点
            }

        }

        return result;
    }
}
