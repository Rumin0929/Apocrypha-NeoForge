package com.rumin.apocrypha.util.functions;

import com.rumin.apocrypha.entity.ModEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.cubemob.Slime;
import net.minecraft.world.entity.monster.zombie.Zombie;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;

public final class MobTransmuter {
    private MobTransmuter() {
    }

    private record Rule(Predicate<Mob> matcher, Consumer<Mob> action) {
    }

    private static final List<Rule> STATE_RULES = List.of(
            new Rule(
                    mob -> mob instanceof Zombie zombie && zombie.isBaby(),
                    mob -> ((Zombie) mob).setBaby(false)
            ),
            new Rule(
                    mob -> mob instanceof Slime slime && slime.getSize() > 1,
                    mob -> ((Slime) mob).setSize(1, true)
            )
    );

    private static final Map<EntityType<?>, EntityType<?>> TYPE_RULES = new HashMap<>();

    static {
        TYPE_RULES.put(EntityTypes.HUSK, EntityTypes.ZOMBIE);
        TYPE_RULES.put(EntityTypes.DROWNED, EntityTypes.ZOMBIE);
        TYPE_RULES.put(EntityTypes.GIANT, EntityTypes.ZOMBIE);
        TYPE_RULES.put(EntityTypes.FROSTBITE, EntityTypes.ZOMBIE);
        TYPE_RULES.put(EntityTypes.SKELETON, EntityTypes.ZOMBIE);
        TYPE_RULES.put(EntityTypes.STRAY, EntityTypes.SKELETON);
        TYPE_RULES.put(EntityTypes.BOGGED, EntityTypes.SKELETON);
        TYPE_RULES.put(EntityTypes.PARCHED, EntityTypes.SKELETON);
        TYPE_RULES.put(EntityTypes.WITHER_SKELETON, EntityTypes.SKELETON);
        TYPE_RULES.put(EntityTypes.EVOKER, EntityTypes.WITCH);
        TYPE_RULES.put(EntityTypes.ILLUSIONER, EntityTypes.WITCH);
        TYPE_RULES.put(EntityTypes.WITCH, EntityTypes.VILLAGER);
        TYPE_RULES.put(EntityTypes.ZOMBIE_VILLAGER, EntityTypes.VILLAGER);
        TYPE_RULES.put(EntityTypes.PILLAGER, EntityTypes.VILLAGER);
        TYPE_RULES.put(EntityTypes.VINDICATOR, EntityTypes.VILLAGER);
        TYPE_RULES.put(EntityTypes.CAVE_SPIDER, EntityTypes.SPIDER);
        TYPE_RULES.put(EntityTypes.ENDERMAN, EntityTypes.ENDERMITE);
        TYPE_RULES.put(EntityTypes.GUARDIAN, EntityTypes.COD);
        TYPE_RULES.put(EntityTypes.ZOGLIN, EntityTypes.HOGLIN);
        TYPE_RULES.put(EntityTypes.HOGLIN, EntityTypes.PIG);
        TYPE_RULES.put(EntityTypes.PIGLIN_BRUTE, EntityTypes.PIGLIN);
        TYPE_RULES.put(EntityTypes.ZOMBIFIED_PIGLIN, EntityTypes.PIGLIN);
        TYPE_RULES.put(EntityTypes.PIGLIN, EntityTypes.PIG);
        TYPE_RULES.put(EntityTypes.CREEPER, EntityTypes.PIG);
        TYPE_RULES.put(EntityTypes.PHANTOM, EntityTypes.BAT);
        TYPE_RULES.put(EntityTypes.ZOMBIE_NAUTILUS, EntityTypes.NAUTILUS);
        TYPE_RULES.put(EntityTypes.ZOMBIE_HORSE, EntityTypes.HORSE);
        TYPE_RULES.put(EntityTypes.SKELETON_HORSE, EntityTypes.HORSE);
        TYPE_RULES.put(EntityTypes.VEX, EntityTypes.ALLAY);
        TYPE_RULES.put(EntityTypes.GHAST, EntityTypes.CAT);
        TYPE_RULES.put(EntityTypes.GLOW_SQUID, EntityTypes.SQUID);
        TYPE_RULES.put(EntityTypes.MOOSHROOM, EntityTypes.COW);
        TYPE_RULES.put(EntityTypes.CAMEL_HUSK, EntityTypes.CAMEL);
        TYPE_RULES.put(EntityTypes.TRADER_LLAMA, EntityTypes.LLAMA);
        TYPE_RULES.put(EntityTypes.FROG, EntityTypes.TADPOLE);
    }

    public static void transmuteAround(ServerPlayer serverPlayer, double radius) {
        ServerLevel serverLevel = (ServerLevel) serverPlayer.level();
        for (Mob mob : serverLevel.getEntitiesOfClass(
                Mob.class,
                serverPlayer.getBoundingBox().inflate(radius))) {
            if (applyStateRules(mob)) {
                continue;
            }
            applyTypeRules(mob);
        }
    }

    private static boolean applyStateRules(Mob mob) {
        for (Rule rule : STATE_RULES) {
            if (rule.matcher().test(mob)) {
                rule.action().accept(mob);
                return true;
            }
        }

        return false;
    }

    @SuppressWarnings("unchecked")
    private static void applyTypeRules(Mob mob) {
        EntityType<?> targetType = TYPE_RULES.get(mob.getType());
        if (targetType == null) {
            return;
        }
        mob.convertTo(
                (EntityType<Mob>) targetType,
                ConversionParams.single(mob, true, true),
                EntitySpawnReason.CONVERSION,
                convertedMob -> {
                }
        );
    }
}
