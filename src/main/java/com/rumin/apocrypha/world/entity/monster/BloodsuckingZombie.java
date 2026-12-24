package com.rumin.apocrypha.world.entity.monster;

import com.mojang.logging.LogUtils;
import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import com.rumin.apocrypha.tags.ModItemTags;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import org.slf4j.Logger;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class BloodsuckingZombie extends Zombie {
    public BloodsuckingZombie(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
    }

    public static final Logger LOGGER = LogUtils.getLogger();

    @SubscribeEvent
    public static void bloodSuck(LivingDamageEvent.Post event) {
        if (!(event.getSource().getEntity() instanceof BloodsuckingZombie bloodsuckingZombie)) return;

        float healAmount;
        if (!bloodsuckingZombie.hasEffect(ApocryphaMobEffects.BLOODLUST)) {
            healAmount = event.getHealthDamage();
        } else {
            healAmount = (float) (event.getHealthDamage() * 1.5);
        }
        bloodsuckingZombie.heal(healAmount);
        if (healAmount <= 0) return;
        bloodsuckingZombie.addEffect(new MobEffectInstance(ApocryphaMobEffects.BLOODLUST, 100, 0));
        bloodsuckingZombie.playSound(SoundEvents.WITHER_AMBIENT, 0.5F, 0.5F);
    }

    @SubscribeEvent
    public static void silverAfraid(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof BloodsuckingZombie bloodsuckingZombie)) return;
        ItemStack weapon = event.getSource().getWeaponItem();
        if (weapon == null) return;
        if (weapon.is(ModItemTags.SILVER_TOOL)) {
            event.setAmount(event.getAmount() + 2.5F);
            bloodsuckingZombie.removeEffect(ApocryphaMobEffects.BLOODLUST);
        }
    }
}
