package com.rumin.apocrypha.world.item.magic_item;

import com.rumin.apocrypha.toolbox.functions.SonicAttack;
import com.rumin.apocrypha.toolbox.util.ExpManager;
import com.rumin.apocrypha.toolbox.util.MagicItemUsing;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;

import java.util.List;

public class ShriekHornItem extends Item {
    public ShriekHornItem(Properties properties) {
        super(properties);
    }

    private static final int MAGIC_CONDUCTION = 60;
    private static final int MAGIC_STORAGE = 100;

    private static final double BASE_EXPERIENCE_COST = 6.97; //常态约为9
    private static final double BASE_DAMAGE = 3;

    private static final int CHARGE_TICKS = 5;

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        MagicItemUsing magicItemUsing = new MagicItemUsing(MAGIC_CONDUCTION, MAGIC_STORAGE, player, BASE_EXPERIENCE_COST, BASE_DAMAGE);
        if (!magicItemUsing.canPayExperience()) {
            return InteractionResult.FAIL;
        }
        player.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity user) {
        return CHARGE_TICKS;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.BOW;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity user) {
        if (!(user instanceof ServerPlayer serverPlayer)) return stack;
        if (!(level instanceof ServerLevel serverLevel)) return stack;
        MagicItemUsing magicItemUsing = new MagicItemUsing(MAGIC_CONDUCTION, MAGIC_STORAGE, serverPlayer, BASE_EXPERIENCE_COST, BASE_DAMAGE);
        if (!magicItemUsing.canPayExperience()) return stack;

        SonicAttack sonicAttack = new SonicAttack();
        List<Mob> mobs = level.getEntitiesOfClass(Mob.class, serverPlayer.getBoundingBox().inflate(5));
        for (Mob mob : mobs) {
            sonicAttack.sonicWaveHurt(serverLevel, serverPlayer, mob, magicItemUsing.getFinalDamage());
            sonicAttack.push(serverPlayer, mob, 0.3, 4);
        }

        sendParticles(serverLevel, serverPlayer);
        level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), SoundEvents.SCULK_SHRIEKER_SHRIEK, SoundSource.PLAYERS, 1.0F, 1.0F);

        magicItemUsing.costExperience();
        stack.hurtAndBreak(1, serverPlayer, serverPlayer.getUsedItemHand());
        return stack;
    }

    private static void sendParticles(ServerLevel serverLevel, ServerPlayer serverPlayer) {
        serverLevel.sendParticles(ParticleTypes.SCULK_SOUL,
                serverPlayer.getX(), serverPlayer.getY() + 0.7, serverPlayer.getZ(),
                35, 1.5, 0.4, 1.5, 0.03);
    }

}
