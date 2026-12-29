package com.rumin.apocrypha.world.entity.monster.sculk;

import com.rumin.apocrypha.tags.ModDamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;

public interface MagicResistance {
    public abstract float getMagicResistance();

    public default float resistMagic(DamageSource damageSource, float amount) {
        if (damageSource.is(ModDamageTypeTags.IS_MAGIC)) {
            amount = amount * (1 - this.getMagicResistance());
        }
        return amount;
    }
}
