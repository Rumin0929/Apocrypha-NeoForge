package com.rumin.apocrypha.entity.monster.sculk;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.level.Level;

public class SculkSkeleton extends Skeleton {
    public SculkSkeleton(EntityType<? extends Skeleton> type, Level level) {
        super(type, level);
    }
}
