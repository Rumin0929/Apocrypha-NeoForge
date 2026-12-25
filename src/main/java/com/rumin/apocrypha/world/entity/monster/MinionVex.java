package com.rumin.apocrypha.world.entity.monster;

import com.rumin.apocrypha.Apocrypha;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

import javax.annotation.Nullable;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public class MinionVex extends Vex {
    public MinionVex(EntityType<? extends Vex> type, Level level) {
        super(type, level);
        this.xpReward = 0;
    }

    private static final int TARGET_CHECK_INTERVAL = 10;
    private static final int HOVER_ORIGIN_INTERVAL = 10;
    private static final float EVASION_CHANCE = 0.6F;

    private @Nullable EntityReference<Player> summoner;

    public void setSummoner(Player player) {
        this.summoner = EntityReference.of(player);
    }

    private @Nullable Player getSummoner() {
        return EntityReference.getPlayer(this.summoner, this.level());
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) return;

        Player owner = this.getSummoner();
        if (owner == null) return;

        LivingEntity ownerTarget = owner.getLastHurtMob();

        if (this.tickCount % HOVER_ORIGIN_INTERVAL == 0) {
            if (ownerTarget != null && ownerTarget.isAlive() && ownerTarget != owner && this.getTarget() == ownerTarget) {
                this.setBoundOrigin(ownerTarget.blockPosition());
            } else {
                this.setBoundOrigin(owner.blockPosition());
            }
        }


        if (this.tickCount % TARGET_CHECK_INTERVAL != 0) return;

        if (this.getTarget() != null && !this.getTarget().isAlive()) {
            this.setTarget(null);
        }

        if (ownerTarget != null && ownerTarget.isAlive() && ownerTarget != owner) {
            this.setTarget(ownerTarget);
        }

        ownerTarget = owner.getLastHurtByMob();
        if (ownerTarget != null && ownerTarget.isAlive() && ownerTarget != owner) {
            this.setTarget(ownerTarget);
        }
    }

    @Override
    public boolean canAttack(LivingEntity target) {
        return target != this.getSummoner() && super.canAttack(target);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.summoner = EntityReference.read(input, "apocrypha_summoner");
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        EntityReference.store(this.summoner, output, "apocrypha_summoner");
    }

    @SubscribeEvent
    public static void onDamage(LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof MinionVex minionVex)) return;
        if (event.getSource().is(DamageTypes.STARVE)) return;
        if (minionVex.getRandom().nextFloat() < EVASION_CHANCE) {
            event.setCanceled(true);
        }
    }

}
