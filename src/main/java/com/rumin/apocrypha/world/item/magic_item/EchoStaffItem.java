package com.rumin.apocrypha.world.item.magic_item;

import com.rumin.apocrypha.toolbox.functions.LookedAtMob;
import com.rumin.apocrypha.toolbox.functions.SonicAttack;
import com.rumin.apocrypha.toolbox.util.MagicItemUsing;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;

import java.util.List;

public class EchoStaffItem extends Item {
    public EchoStaffItem(Properties properties) {
        super(properties);
    }

    private static final int MAGIC_CONDUCTION = 80;
    private static final int MAGIC_STORAGE = 150;

    private static final double BASE_EXPERIENCE_COST = 8.05; //常态约为9
    private static final double BASE_DAMAGE = 7;

    private static final int CHARGE_TICKS = 20;

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        MagicItemUsing magicItemUsing = new MagicItemUsing(MAGIC_CONDUCTION, MAGIC_STORAGE, player, BASE_EXPERIENCE_COST, BASE_DAMAGE);
        if (!magicItemUsing.canPayExperience()) return InteractionResult.FAIL;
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
        if (level.isClientSide()) return stack;
        MagicItemUsing magicItemUsing = new MagicItemUsing(MAGIC_CONDUCTION, MAGIC_STORAGE, serverPlayer, BASE_EXPERIENCE_COST, BASE_DAMAGE);
        if (!magicItemUsing.canPayExperience()) return stack;

        LookedAtMob lookedAtMob = LookedAtMob.ECHO_STAFF;
        Mob target = lookedAtMob.findMob(serverPlayer);
        if (target == null) return stack;

        if (target.getType().equals(EntityTypes.WARDEN)) {
            serverPlayer.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0));
            level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), SoundEvents.SCULK_SHRIEKER_SHRIEK, SoundSource.PLAYERS, 1.0F, 1.0F);

            magicItemUsing.costExperience();
            return stack;
        }

        SonicAttack sonicAttack = new SonicAttack();
        sonicAttack.sonicWaveHurt((ServerLevel) level, serverPlayer, target, magicItemUsing.getFinalDamage());


        List<Mob> mobs = level.getEntitiesOfClass(Mob.class, target.getBoundingBox().inflate(4));
        for (Mob mob : mobs) {
            sonicAttack.push(serverPlayer, mob, 0.5, 2.5);
        }

        sonicAttack.sendParticles((ServerLevel) level, serverPlayer, target);
        level.playSound(null, serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), SoundEvents.WARDEN_SONIC_BOOM, SoundSource.PLAYERS, 1.0F, 1.0F);

        magicItemUsing.costExperience();
        stack.hurtAndBreak(1, serverPlayer, serverPlayer.getUsedItemHand());
        return stack;
    }
}
