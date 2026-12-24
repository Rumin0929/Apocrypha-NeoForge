package com.rumin.apocrypha.world.entity.misc;

import com.rumin.apocrypha.world.entity.ModEntities;
import com.rumin.apocrypha.world.item.ModItems;
import com.rumin.apocrypha.toolbox.functions.SonicAttack;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableBallProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

import java.util.List;

public class ThrownCrackedEcho extends ThrowableBallProjectile {
    public ThrownCrackedEcho(EntityType<? extends ThrownCrackedEcho> type, Level level) {
        super(type, level);
    }

    public ThrownCrackedEcho(Level level, LivingEntity owner, ItemStack stack) {
        super(ModEntities.THROWN_CRACKED_ECHO.get(), owner, level, stack);
    }

    public ThrownCrackedEcho(Level level, double x, double y, double z, ItemStack stack) {
        super(ModEntities.THROWN_CRACKED_ECHO.get(), x, y, z, level, stack);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.CRACKED_ECHO.get();
    }

    @Override
    protected int getDamage(EntityHitResult hitResult) {
        return 15;
    }

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        super.onHitEntity(hit);
        if (!(hit.getEntity() instanceof LivingEntity hitEntity)) return;
        if (!(hitEntity.level() instanceof ServerLevel serverLevel)) return;
        List<LivingEntity> livingEntityList = serverLevel.getEntitiesOfClass(
                LivingEntity.class, hitEntity.getBoundingBox().inflate(5),
                e -> (e != hitEntity)
        );
        SonicAttack sonicAttack = new SonicAttack();
        for (LivingEntity livingEntity : livingEntityList) {
            sonicAttack.sonicWaveHurt(serverLevel, (LivingEntity) this.getOwner(), livingEntity, 12);
            sonicAttack.push(hitEntity, livingEntity, 0.5, 1.0);
            sonicAttack.sendParticles(serverLevel, hitEntity, livingEntity);
        }
    }

    @Override
    protected SoundEvent getHitSound() {
        return null;
    }
}
