package com.rumin.apocrypha.world.item.enchantment;

import com.rumin.apocrypha.Apocrypha;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class FoolUpright {
    private static boolean homeActive = false;
    private static final double TURN_TO = 0.3;
    private static final long FIND_FRONT_TICKS = 4;

    @SubscribeEvent
    public static void onArrowJoinLevel(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) return;
        if (!(event.getEntity() instanceof AbstractArrow abstractArrow)) return;
        if (!(abstractArrow.getOwner() instanceof Player player)) return;
        ItemStack bow = abstractArrow.getWeaponItem();
        if (bow == null) return;
        if (!(ModEnchantments.getFoolUprightLevel(event.getLevel(), bow) > 0)) return;
        abstractArrow.setCritArrow(false);
        homeActive = true;
    }

    @SubscribeEvent
    public static void tick(PlayerTickEvent.Post event) {
        if (!homeActive) return;
        Level level = event.getEntity().level();
        findArrow(level, event.getEntity());
    }

    public static void findArrow(Level level, Player player) {
        List<AbstractArrow> arrows = level.getEntitiesOfClass(AbstractArrow.class, player.getBoundingBox().inflate(96));
        boolean hasArrow = false;
        for (AbstractArrow arrow : arrows) {
            if (arrow.getOwner() != player) continue;
            if (!arrow.isPushedByFluid()) continue;
            hasArrow = true;
            arrowHoming(level, arrow);
        }
        if (!hasArrow) {
            homeActive = false;
        }
    }

    public static Mob findFrontTarget(Level level, AbstractArrow abstractArrow) {
        List<Mob> nearbyMobs = level.getEntitiesOfClass(Mob.class, abstractArrow.getBoundingBox().inflate(24));
        List<Mob> frontMobs = new ArrayList<>();

        Vec3 arrowDirection = abstractArrow.getDeltaMovement().normalize();
        Vec3 arrowPosition = abstractArrow.getBoundingBox().getCenter();
        double passDotProduct = 0.2;

        for (Mob mob : nearbyMobs) {
            Vec3 directionToMob = mob.getBoundingBox().getCenter()
                    .subtract(arrowPosition)
                    .normalize();

            double dotProduct = arrowDirection.dot(directionToMob);
            if (dotProduct > passDotProduct) {
                frontMobs.add(mob);
            }
        }

        return findNearbyTarget(abstractArrow, frontMobs);
    }

    public static Mob findNearbyTarget(AbstractArrow abstractArrow, List<Mob> nearbyMobs) {
        Mob targetMob = null;
        double nearbyDistance = 0;
        Vec3 arrowPosition = abstractArrow.getBoundingBox().getCenter();

        for (Mob mob : nearbyMobs) {
            double distance = arrowPosition.distanceTo(mob.getBoundingBox().getCenter());
            if (nearbyDistance == 0 || distance < nearbyDistance) {
                targetMob = mob;
                nearbyDistance = distance;
            }
        }
        return targetMob;
    }

    public static Mob findNearbyTarget(Level level, AbstractArrow abstractArrow) {
        List<Mob> nearbyMobs = level.getEntitiesOfClass(Mob.class, abstractArrow.getBoundingBox().inflate(24));
        Mob targetMob = null;
        double nearbyDistance = 0;
        Vec3 arrowPosition = abstractArrow.getBoundingBox().getCenter();

        for (Mob mob : nearbyMobs) {
            double distance = arrowPosition.distanceTo(mob.getBoundingBox().getCenter());
            if (nearbyDistance == 0 || distance < nearbyDistance) {
                targetMob = mob;
                nearbyDistance = distance;
            }
        }
        return targetMob;
    }


    public static void arrowHoming(Level level, AbstractArrow abstractArrow) {
        Mob targetMob;
        if (abstractArrow.tickCount <= FIND_FRONT_TICKS) {
            targetMob = findFrontTarget(level, abstractArrow);
        } else {
            targetMob = findNearbyTarget(level, abstractArrow);
        }

        if (targetMob == null) return;

        Vec3 targetPosition = targetMob.getBoundingBox().getCenter();

        Vec3 currentDirection = abstractArrow.getDeltaMovement().normalize();
        Vec3 targetDirection = targetPosition.subtract(abstractArrow.getBoundingBox().getCenter()).normalize();
        Vec3 finalDirection = currentDirection.scale(1 - TURN_TO).add(targetDirection.scale(TURN_TO));

        if (finalDirection.lengthSqr() < 1.0E-7) {
            finalDirection = targetDirection;
        }

        double speed = abstractArrow.getDeltaMovement().length();
        abstractArrow.setDeltaMovement(finalDirection.normalize().scale(speed));
    }
}
