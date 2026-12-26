package com.rumin.apocrypha.world.item.weapon;

import com.mojang.logging.LogUtils;
import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.attachment.ModAttachments;
import com.rumin.apocrypha.world.effect.ApocryphaMobEffects;
import com.rumin.apocrypha.world.item.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import org.slf4j.Logger;

import java.util.List;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class SwordOfShechemItem extends Item {
    public SwordOfShechemItem(Properties properties) {
        super(properties);
    }

    private static final double SPLASH_RADIUS = 3;
    private static Holder<DamageType> type = null;
    public static final Logger LOGGER = LogUtils.getLogger();

    private Holder<DamageType> getType(ServerLevel serverLevel) {
        if (type == null) {
            type = serverLevel.registryAccess()
                    .lookupOrThrow(Registries.DAMAGE_TYPE)
                    .getOrThrow(ResourceKey.create(
                            Registries.DAMAGE_TYPE,
                            Identifier.fromNamespaceAndPath("minecraft", "magic")
                    ));
        }
        return type;
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity victim, LivingEntity attacker) {
        if (victim.hasEffect(ApocryphaMobEffects.SHECHEM_CURSE)) {
            if (!attacker.level().isClientSide()) {
                ServerLevel serverLevel = (ServerLevel) attacker.level();
                List<Mob> mobs = serverLevel.getEntitiesOfClass(
                        Mob.class, victim.getBoundingBox().inflate(SPLASH_RADIUS)
                );

                Holder<DamageType> damageType = getType(serverLevel);
                victim.damageCooldownTime = 0;
                for (Mob mob : mobs) {
                    mob.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 100, 1));
                    if (mob.equals(victim)) {
                        mob.hurtServer(serverLevel, new DamageSource(damageType, attacker),
                                Math.clamp(mob.getHealth() / 2, 2, 4));
                    } else {
                        mob.hurtServer(serverLevel, new DamageSource(damageType, attacker),
                                Math.clamp(mob.getHealth() / 2, 4, 8));
                    }
                }
            }
        }
    }

    @SubscribeEvent
    public static void onDamage(LivingDamageEvent.Post event) {
        if (event.getInflictedDamage() <= 0) return;
        if (!event.getEntity().getMainHandItem().is(ModItems.SWORD_OF_SHECHEM)) return;
        if (!(event.getSource().getEntity() instanceof LivingEntity livingEntity)) return;
        livingEntity.addEffect(new MobEffectInstance(ApocryphaMobEffects.SHECHEM_CURSE, 200, 0));
        livingEntity.setData(ModAttachments.SHECHEM_CURSED, true);
    }
}
