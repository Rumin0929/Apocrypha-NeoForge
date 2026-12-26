package com.rumin.apocrypha.world.item.relic;

import com.rumin.apocrypha.Apocrypha;
import com.rumin.apocrypha.tags.ModEffectTags;
import com.rumin.apocrypha.tags.ModItemTags;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;

import java.util.List;

@EventBusSubscriber(modid = Apocrypha.MOD_ID)
public final class RelicUsing {
    public enum RelicTag {
        HOLY(ModItemTags.HOLY, ModEffectTags.HOLY),
        VAMPIRE(ModItemTags.VAMPIRE, ModEffectTags.VAMPIRE);

        final TagKey<Item> itemTag;
        final TagKey<MobEffect> effectTag;

        RelicTag(TagKey<Item> itemTag, TagKey<MobEffect> effectTag) {
            this.itemTag = itemTag;
            this.effectTag = effectTag;
        }
    }


    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onUsingRelic(LivingEntityUseItemEvent.Finish event) {
        if (!event.getItem().is(ModItemTags.RELIC)) return;
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) return;
        if (!(event.getEntity().level() instanceof ServerLevel serverLevel)) return;

        List<TagKey<Item>> tagKeyList = event.getItem().tags().toList();
        RelicTag relicFaction = null;

        for (RelicTag relicTag : RelicTag.values()) {
            if (relicFaction != null) break;
            for (TagKey<Item> tagKey : tagKeyList) {
                if (tagKey.equals(relicTag.itemTag)) {
                    relicFaction = relicTag;
                    break;
                }
            }
        }

        for (RelicTag otherRelicFaction : RelicTag.values()) {
            if (otherRelicFaction == relicFaction) continue;
            for (MobEffectInstance instance : event.getEntity().getActiveEffects()) {
                if (!instance.getEffect().is(otherRelicFaction.effectTag)) continue;
                LightningBolt lightningBolt = EntityTypes.LIGHTNING_BOLT.create(serverLevel, EntitySpawnReason.MOB_SUMMONED);
                if (lightningBolt == null) return;
                lightningBolt.snapTo(serverPlayer.getX(), serverPlayer.getY(), serverPlayer.getZ(), 0.0F, 0.0F);
                serverLevel.addFreshEntity(lightningBolt);
                return;
            }
        }

        Identifier itemId = BuiltInRegistries.ITEM.getKey(event.getItem().getItem());
        String effectPath = itemId.getPath();

        Holder<MobEffect> effect = serverLevel.registryAccess()
                .lookupOrThrow(Registries.MOB_EFFECT)
                .getOrThrow(ResourceKey.create(
                        Registries.MOB_EFFECT,
                        Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, effectPath))
                );

        serverPlayer.addEffect(new MobEffectInstance(effect, -1, 0, false, false, false));
    }
}
