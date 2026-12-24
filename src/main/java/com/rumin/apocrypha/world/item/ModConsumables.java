package com.rumin.apocrypha.world.item;

import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ClearAllStatusEffectsConsumeEffect;

import java.util.List;

public class ModConsumables {
    //    塔罗牌
    public static final Consumable FOOL_CARD = ModConsumables.defaultTarot()
            .onConsume(
                    new ClearAllStatusEffectsConsumeEffect()
            ).build();

    public static final Consumable MAGICIAN_CARD = ModConsumables.defaultTarot().build();
    public static final Consumable EMPRESS_CARD = ModConsumables.defaultTarot().build();

    public static final Consumable HIGH_PRIESTESS_CARD = ModConsumables.defaultTarot()
            .onConsume(
                    new ApplyStatusEffectsConsumeEffect(
                            new MobEffectInstance(ApocryphaMobEffects.INSIGHT, 180 * 20, 0)
                    )
            ).build();

    public static final Consumable HIEROPHANT_CARD = ModConsumables.defaultTarot().build();
    public static final Consumable LOVERS_CARD = ModConsumables.defaultTarot().build();

    public static final Consumable CHARIOT_CARD = ModConsumables.defaultTarot()
            .onConsume(
                    new ApplyStatusEffectsConsumeEffect(
                            List.of(
                                    new MobEffectInstance(MobEffects.SPEED, 2400, 31),
                                    new MobEffectInstance(MobEffects.JUMP_BOOST, 2400, 2),
                                    new MobEffectInstance(ApocryphaMobEffects.HEMOPHOBIA, 2400, 0)
                            )
                    )
            ).build();

    public static final Consumable STRENGTH_CARD = ModConsumables.defaultTarot()
            .onConsume(
                    new ApplyStatusEffectsConsumeEffect(
                            List.of(
                                    new MobEffectInstance(ApocryphaMobEffects.LION_HEART, 180 * 20, 0)
                            )
                    )).build();

    public static final Consumable HERMIT_CARD = ModConsumables.defaultTarot().build();

    public static final Consumable WHEEL_OF_FORTUNE_CARD = ModConsumables.defaultTarot()
            .onConsume(
                    new ApplyStatusEffectsConsumeEffect(
                            new MobEffectInstance(MobEffects.LUCK, 1800 * 20, 3)
                    )
            ).build();

    public static final Consumable JUSTICE_CARD = ModConsumables.defaultTarot().build();

    public static final Consumable HANGED_MAN_CARD = ModConsumables.defaultTarot()
            .onConsume(
                    new ApplyStatusEffectsConsumeEffect(
                            new MobEffectInstance(ApocryphaMobEffects.HANGED_MAN, 60 * 20, 0)
                    )
            ).build();

    public static final Consumable DEATH_CARD = ModConsumables.defaultTarot()
            .onConsume(
                    new ApplyStatusEffectsConsumeEffect(
                            new MobEffectInstance(ApocryphaMobEffects.GHOST, 1200 * 20, 0, false, true)
                    )
            ).build();

    public static final Consumable TEMPERANCE_CARD = ModConsumables.defaultTarot()
            .onConsume(
                    new ApplyStatusEffectsConsumeEffect(
                            new MobEffectInstance(ApocryphaMobEffects.TEMPERANCE, -1, 0)
                    )
            ).build();

    public static final Consumable DEVIL_CARD = ModConsumables.defaultTarot().build();
    public static final Consumable TOWER_CARD = ModConsumables.defaultTarot().build();
    public static final Consumable STAR_CARD = ModConsumables.defaultTarot().build();
    public static final Consumable MOON_CARD = ModConsumables.defaultTarot().build();
    public static final Consumable SUN_CARD = ModConsumables.defaultTarot().build();
    public static final Consumable JUDGEMENT_CARD = ModConsumables.defaultTarot().build();

    public static final Consumable CARD_WHEEL_OF_FORTUNE_CARD = ModConsumables.defaultTarot().build();
    public static final Consumable CARD_MOON = ModConsumables.defaultTarot().build();
    public static final Consumable CARD_SUN = ModConsumables.defaultTarot().build();

    //    其他消耗道具
    public static final Consumable WHITE_KEY = ModConsumables.defaultTarot()
            .onConsume(
                    new ApplyStatusEffectsConsumeEffect(
                            new MobEffectInstance(ApocryphaMobEffects.DIVINE_AEGIS, -1, 0)
                    )
            ).build();

    //    食物
    public static final Consumable OOZING_ROTTEN_FLESH = ModConsumables.defaultFood()
            .onConsume(
                    new ApplyStatusEffectsConsumeEffect(
                            List.of(
                                    new MobEffectInstance(MobEffects.HUNGER, 600, 0),
                                    new MobEffectInstance(ApocryphaMobEffects.BLOODLUST, 100, 0)
                            ), 0.8F
                    )).build();
    public static final Consumable MAGIC_POWER_POTION = ModConsumables.defaultDrink()
            .onConsume(
                    new ApplyStatusEffectsConsumeEffect(
                            new MobEffectInstance(ApocryphaMobEffects.MAGIC_POWER, 60 * 20, 0)
                    )
            ).build();


    //    圣遗物
    public static final Consumable RELIC = ModConsumables.defaultRelic().build();


    public static Consumable.Builder defaultTarot() {
        return Consumable.builder().consumeSeconds(0F).animation(ItemUseAnimation.NONE).sound(SoundEvents.BOOK_PAGE_TURN).hasConsumeParticles(false);
    }

    public static Consumable.Builder defaultRelic() {
        return Consumable.builder().consumeSeconds(0.1F).animation(ItemUseAnimation.NONE).sound(SoundEvents.TRIDENT_THUNDER).hasConsumeParticles(false);
    }

    public static Consumable.Builder defaultFood() {
        return Consumable.builder().consumeSeconds(1.6F).animation(ItemUseAnimation.EAT).sound(SoundEvents.GENERIC_EAT).hasConsumeParticles(true);
    }

    public static Consumable.Builder defaultDrink() {
        return Consumable.builder().consumeSeconds(1.6F).animation(ItemUseAnimation.DRINK).sound(SoundEvents.GENERIC_DRINK).hasConsumeParticles(false);
    }

}