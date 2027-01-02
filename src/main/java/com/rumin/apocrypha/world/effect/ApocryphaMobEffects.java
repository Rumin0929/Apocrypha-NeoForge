package com.rumin.apocrypha.world.effect;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.world.attribute.ModAttributes;
import com.rumin.apocrypha.world.effect.relic.BerserkBloodRingEffect;
import com.rumin.apocrypha.world.effect.relic.HolyGrailEffect;
import com.rumin.apocrypha.world.effect.relic.MatinsEffect;
import com.rumin.apocrypha.world.effect.relic.WaferEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class ApocryphaMobEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, Apocrypha.MOD_ID);

    //  状态效果
    public static final DeferredHolder<MobEffect, MobEffect> INVULNERABILITY =
            EFFECTS.register("invulnerability", () -> new InvulnerabilityEffect(MobEffectCategory.BENEFICIAL, 16766720));
    public static final DeferredHolder<MobEffect, MobEffect> HEMOPHOBIA =
            EFFECTS.register("hemophobia", () -> new HemophobiaEffect(MobEffectCategory.HARMFUL, 7043727));
    public static final DeferredHolder<MobEffect, MobEffect> GHOST =
            EFFECTS.register("ghost", () -> new GhostEffect(MobEffectCategory.NEUTRAL, 2367022) {
                {
                    addAttributeModifier(Attributes.ATTACK_DAMAGE,
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.ghost"),
                            0.35, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
                    addAttributeModifier(ModAttributes.MAGIC_POWER,
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.ghost"),
                            40, AttributeModifier.Operation.ADD_VALUE);

                }
            });
    public static final DeferredHolder<MobEffect, MobEffect> INSIGHT =
            EFFECTS.register("insight", () -> new InsightEffect(MobEffectCategory.NEUTRAL, 5231103));
    public static final DeferredHolder<MobEffect, MobEffect> DIVINE_AEGIS =
            EFFECTS.register("divine_aegis", () -> new DivineAegisEffect(MobEffectCategory.BENEFICIAL, 6933444));
    public static final DeferredHolder<MobEffect, MobEffect> TEMPERANCE =
            EFFECTS.register("temperance", () -> new TemperanceEffect(MobEffectCategory.NEUTRAL, 10729632));
    public static final DeferredHolder<MobEffect, MobEffect> HANGED_MAN =
            EFFECTS.register("hanged_man", () -> new MobEffect(MobEffectCategory.NEUTRAL, 11111625) {
                {
                    addAttributeModifier(Attributes.GRAVITY,
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.hanged_man"),
                            -0.08, AttributeModifier.Operation.ADD_VALUE);
                }
            });
    public static final DeferredHolder<MobEffect, MobEffect> BLOODLUST =
            EFFECTS.register("bloodlust", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 7606302) {
                {
                    addAttributeModifier(Attributes.ATTACK_DAMAGE,
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.bloodlust"),
                            2, AttributeModifier.Operation.ADD_VALUE);
                    addAttributeModifier(Attributes.MOVEMENT_SPEED,
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.bloodlust"),
                            0.2, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
                }
            });
    public static final DeferredHolder<MobEffect, MobEffect> SHECHEM_CURSE =
            EFFECTS.register("shechem_curse", () -> new MobEffect(MobEffectCategory.HARMFUL, 5639186) {
            });
    public static final DeferredHolder<MobEffect, MobEffect> FANG_TARGET =
            EFFECTS.register("fang_target", () -> new MobEffect(MobEffectCategory.NEUTRAL, 338482) {
            });
    public static final DeferredHolder<MobEffect, MobEffect> LION_HEART =
            EFFECTS.register("lion_heart", () -> new LionHeartEffect(MobEffectCategory.BENEFICIAL, 16752172) {
                {
                    addAttributeModifier(Attributes.KNOCKBACK_RESISTANCE,
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.lion_heart"),
                            0.8, AttributeModifier.Operation.ADD_VALUE);
                }
            });
    public static final DeferredHolder<MobEffect, MobEffect> MAGIC_POWER =
            EFFECTS.register("magic_power", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 7215587) {
                {
                    addAttributeModifier(ModAttributes.MAGIC_POWER,
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.magic_power"),
                            20, AttributeModifier.Operation.ADD_VALUE);
                }
            });
    public static final DeferredHolder<MobEffect, MobEffect> DIVINE_RETRIBUTION =
            EFFECTS.register("divine_retribution", () -> new DivineRetributionEffect(MobEffectCategory.HARMFUL, 6933444));
    public static final DeferredHolder<MobEffect, MobEffect> SCULK_OMEN =
            EFFECTS.register("sculk_omen", () -> new MobEffect(MobEffectCategory.NEUTRAL, 338482) {
            });


    //  神圣圣遗物
    public static final DeferredHolder<MobEffect, MobEffect> WAFER =
            EFFECTS.register("wafer", () -> new WaferEffect(MobEffectCategory.BENEFICIAL, 15526857));
    public static final DeferredHolder<MobEffect, MobEffect> ETERNAL_HEART =
            EFFECTS.register("eternal_heart", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 15398143) {
                {
                    addAttributeModifier(Attributes.MAX_HEALTH,
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.eternal_heart"),
                            8.0, AttributeModifier.Operation.ADD_VALUE);
                }
            });
    public static final DeferredHolder<MobEffect, MobEffect> THORNS_CROWN =
            EFFECTS.register("thorns_crown", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 15398143) {
                {
                    addAttributeModifier(Attributes.ATTACK_DAMAGE,
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.thorns_crown"),
                            2.0, AttributeModifier.Operation.ADD_VALUE);
                    addAttributeModifier(ModAttributes.MAGIC_POWER,
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.thorns_crown"),
                            30, AttributeModifier.Operation.ADD_VALUE);
                }
            });
    public static final DeferredHolder<MobEffect, MobEffect> MATINS =
            EFFECTS.register("matins", () -> new MatinsEffect(MobEffectCategory.BENEFICIAL, 15398143));
    public static final DeferredHolder<MobEffect, MobEffect> RED_STEW =
            EFFECTS.register("red_stew", () -> new MobEffect(MobEffectCategory.BENEFICIAL, 15398143) {
                {
                    addAttributeModifier(Attributes.ATTACK_DAMAGE,
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.red_stew"),
                            4.0, AttributeModifier.Operation.ADD_VALUE);
                    addAttributeModifier(ModAttributes.MAGIC_POWER,
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.red_stew"),
                            15, AttributeModifier.Operation.ADD_VALUE);
                    addAttributeModifier(Attributes.BLOCK_BREAK_SPEED,
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.red_stew"),
                            0.2, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
                }
            });
    public static final DeferredHolder<MobEffect, MobEffect> HOLY_GRAIL =
            EFFECTS.register("holy_grail", () -> new HolyGrailEffect(MobEffectCategory.BENEFICIAL, 1) {
                {
                    addAttributeModifier(ModAttributes.MAGIC_POWER,
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "effect.holy_grail"),
                            40, AttributeModifier.Operation.ADD_VALUE);
                }
            });


    //  血族圣遗物
    public static final DeferredHolder<MobEffect, MobEffect> BERSERK_BLOOD_RING =
            EFFECTS.register("berserk_blood_ring", () -> new BerserkBloodRingEffect(MobEffectCategory.BENEFICIAL, 7606302));


    public static void register(IEventBus bus) {
        EFFECTS.register(bus);
    }


}
