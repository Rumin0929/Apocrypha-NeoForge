package com.rumin.apocrypha.world.item.weapon;

import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class OozingSwordItem extends Item {
    public OozingSwordItem(Properties properties) {
        super(properties);
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity victim, LivingEntity attacker) {
        if (victim.level().isClientSide()) return;
        if (attacker.level().isClientSide()) return;
        if (victim.isAlive()) return;
        if (attacker.hasEffect(ApocryphaMobEffects.BLOODLUST)) {
            attacker.heal(Math.min(victim.getMaxHealth() / 8, 5));
        } else {
            attacker.heal(Math.min(victim.getMaxHealth() / 10, 4));
        }
        attacker.level().playSound(null, attacker.getX(), attacker.getY(), attacker.getZ(), SoundEvents.WITHER_AMBIENT, SoundSource.PLAYERS, 0.5F, 0.5F);
    }
}
