package com.rumin.apocrypha.toolbox.functions;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;

public class ContainerLoot {
    private ContainerLoot() {
    }

    public static SimpleContainer previewLoot(ServerPlayer serverPlayer, RandomizableContainer randomizableContainer) {
        ServerLevel serverLevel = (ServerLevel) serverPlayer.level();
        ResourceKey<LootTable> lootTableKey = randomizableContainer.getLootTable();
        if (lootTableKey == null) return null;

        LootTable lootTable = serverLevel.getServer().reloadableRegistries().getLootTable(lootTableKey);
        LootParams lootParams = new LootParams.Builder(serverLevel)
                .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(randomizableContainer.getBlockPos()))
                .withParameter(LootContextParams.THIS_ENTITY, serverPlayer)
                .withLuck(serverPlayer.getLuck())
                .create(LootContextParamSets.CHEST);

        SimpleContainer temporaryContainer = new SimpleContainer(randomizableContainer.getContainerSize());
        lootTable.fill(temporaryContainer, lootParams, randomizableContainer.getLootTableSeed());
        return temporaryContainer;
    }

    public static void sendLoot(ServerPlayer serverPlayer,SimpleContainer temporaryContainer) {
        MutableComponent message = Component.literal("【洞察】").withStyle(ChatFormatting.AQUA);

        boolean foundAnyItem = false;
        for (int slotIndex = 0; slotIndex < temporaryContainer.getContainerSize(); slotIndex++) {
            ItemStack itemStack = temporaryContainer.getItem(slotIndex);
            if (itemStack.isEmpty()) {
                continue;
            }
            if (foundAnyItem) {
                message.append(Component.literal("、"));
            }
            message.append(itemStack.getHoverName())
                    .append(Component.literal("x" + itemStack.getCount()));
            foundAnyItem = true;
        }

        if (!foundAnyItem) {
            message.append(Component.literal("空箱子"));
        }

        serverPlayer.sendSystemMessage(message);
    }

    public static void rerollLoot(ServerPlayer serverPlayer, RandomizableContainer targetContainer){
        if (targetContainer.getLootTable()==null){
            serverPlayer.sendSystemMessage(Component.literal("这个箱子已经开过了，不能重随").withStyle(ChatFormatting.GRAY));
            return;
        }

        ServerLevel serverLevel=(ServerLevel) serverPlayer.level();

        long newSeed=serverLevel.getRandom().nextLong();
        while (newSeed==0L){
            newSeed=serverLevel.getRandom().nextLong();
        }

        targetContainer.setLootTableSeed(newSeed);

        if (targetContainer instanceof BlockEntity blockEntity){
            blockEntity.setChanged();
        }

        serverPlayer.sendSystemMessage(Component.literal("箱子的内容已被重置").withStyle(ChatFormatting.GOLD));
    }
}
