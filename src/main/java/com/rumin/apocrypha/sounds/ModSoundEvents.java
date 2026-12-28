package com.rumin.apocrypha.sounds;

import com.rumin.apocrypha.Apocrypha;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModSoundEvents {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, Apocrypha.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> SHIELD_BROKE =
            SOUND_EVENTS.register("shield_broke",
                    () -> SoundEvent.createVariableRangeEvent(
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "shield_broke")
                    ));
    public static final DeferredHolder<SoundEvent, SoundEvent> FIRE_AND_BRIMSTONE =
            SOUND_EVENTS.register("fire_and_brimstone",
                    () -> SoundEvent.createVariableRangeEvent(
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "fire_and_brimstone")
                    ));
    public static final DeferredHolder<SoundEvent, SoundEvent> LION_ROAR =
            SOUND_EVENTS.register("lion_roar",
                    () -> SoundEvent.createVariableRangeEvent(
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "lion_roar")
                    ));
    public static final DeferredHolder<SoundEvent, SoundEvent> TEMPERANCE_EFFECT_STOMACH_GROWLING =
            SOUND_EVENTS.register("temperance_effect_stomach_growling",
                    () -> SoundEvent.createVariableRangeEvent(
                            Identifier.fromNamespaceAndPath(Apocrypha.MOD_ID, "temperance_effect_stomach_growling")
                    ));


    public static void register(IEventBus bus) {
        SOUND_EVENTS.register(bus);
    }
}
