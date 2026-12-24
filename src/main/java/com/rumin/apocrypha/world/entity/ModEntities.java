package com.rumin.apocrypha.world.entity;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.world.entity.monster.MinionVex;
import com.rumin.apocrypha.world.entity.monster.BloodsuckingZombie;
import com.rumin.apocrypha.world.entity.monster.sculk.SculkSkeletonSkull;
import com.rumin.apocrypha.world.entity.monster.sculk.sculk_spiders.echo_spider.EchoSpider;
import com.rumin.apocrypha.world.entity.monster.sculk.SculkSkeleton;
import com.rumin.apocrypha.world.entity.monster.sculk.SculkZombie;
import com.rumin.apocrypha.world.entity.monster.sculk.sculk_spiders.fang_spider.FangSpider;
import com.rumin.apocrypha.world.entity.monster.sculk.sculk_spiders.shriek_spider.ShriekSpider;
import com.rumin.apocrypha.world.entity.misc.ThrownCrackedEcho;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, Apocrypha.MOD_ID);

    //    生物
    public static final DeferredHolder<EntityType<?>, EntityType<BloodsuckingZombie>> BLOODSUCKING_ZOMBIE =
            ENTITIES.register("bloodsucking_zombie", id -> EntityType.Builder
                    .of(BloodsuckingZombie::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<MinionVex>> MINION_VEX =
            ENTITIES.register("minion_vex", id -> EntityType.Builder
                    .of(MinionVex::new, MobCategory.MONSTER)
                    .fireImmune()
                    .sized(0.4F, 0.8F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<SculkZombie>> SCULK_ZOMBIE =
            ENTITIES.register("sculk_zombie", id -> EntityType.Builder
                    .of(SculkZombie::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<SculkSkeleton>> SCULK_SKELETON =
            ENTITIES.register("sculk_skeleton", id -> EntityType.Builder
                    .of(SculkSkeleton::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.99F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<SculkSkeletonSkull>> SCULK_SKELETON_SKULL =
            ENTITIES.register("sculk_skeleton_skull", id -> EntityType.Builder
                    .of(SculkSkeletonSkull::new, MobCategory.MONSTER)
                    .sized(0.3125F, 0.3125F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<EchoSpider>> ECHO_SPIDER =
            ENTITIES.register("echo_spider", id -> EntityType.Builder
                    .of(EchoSpider::new, MobCategory.MONSTER)
                    .sized(1.4F, 0.9F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<ShriekSpider>> SHRIEK_SPIDER =
            ENTITIES.register("shriek_spider", id -> EntityType.Builder
                    .of(ShriekSpider::new, MobCategory.MONSTER)
                    .sized(1.4F, 0.9F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    public static final DeferredHolder<EntityType<?>, EntityType<FangSpider>> FANG_SPIDER =
            ENTITIES.register("fang_spider", id -> EntityType.Builder
                    .of(FangSpider::new, MobCategory.MONSTER)
                    .sized(1.4F, 0.9F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));

    //    投掷物
    public static final DeferredHolder<EntityType<?>, EntityType<ThrownCrackedEcho>> THROWN_CRACKED_ECHO =
            ENTITIES.register("thrown_cracked_echo", id -> EntityType.Builder
                    .<ThrownCrackedEcho>of(ThrownCrackedEcho::new, MobCategory.MISC)
                    .noLootTable()
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, id)));


    public static void register(IEventBus bus) {
        ENTITIES.register(bus);
    }

    @SubscribeEvent
    public static void attributes(EntityAttributeCreationEvent event) {
        event.put(BLOODSUCKING_ZOMBIE.get(), Zombie.createAttributes()
                .add(Attributes.ATTACK_DAMAGE, 4)
                .build());
        event.put(MINION_VEX.get(), Vex.createAttributes().build());
        event.put(SCULK_ZOMBIE.get(), Zombie.createAttributes()
                .add(Attributes.ATTACK_DAMAGE, 5)
                .add(Attributes.MAX_HEALTH, 28)
                .add(Attributes.ARMOR, 8)
                .build());
        event.put(SCULK_SKELETON.get(), Skeleton.createAttributes()
                .add(Attributes.ATTACK_DAMAGE, 5)
                .add(Attributes.ARMOR, 2)
                .build());
        event.put(SCULK_SKELETON_SKULL.get(), SculkSkeletonSkull.createAttributes().build());
        event.put(ECHO_SPIDER.get(), Spider.createAttributes()
                .add(Attributes.MAX_HEALTH, 18)
                .add(Attributes.ARMOR, 4)
                .add(Attributes.MOVEMENT_SPEED, 0.4F)
                .build());
        event.put(SHRIEK_SPIDER.get(), Spider.createAttributes()
                .add(Attributes.ATTACK_DAMAGE, 0)
                .add(Attributes.MAX_HEALTH, 24)
                .add(Attributes.ARMOR, 8)
                .add(Attributes.MOVEMENT_SPEED, 0.4F)
                .build());
        event.put(FANG_SPIDER.get(), Spider.createAttributes()
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.MAX_HEALTH, 32)
                .add(Attributes.ARMOR, 12)
                .add(Attributes.MOVEMENT_SPEED, 0.4F)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6)
                .build());
    }

    @SubscribeEvent
    public static void spawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(BLOODSUCKING_ZOMBIE.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Monster::checkMonsterSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }
}
