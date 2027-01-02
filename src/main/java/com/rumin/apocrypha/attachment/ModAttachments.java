package com.rumin.apocrypha.attachment;

import com.mojang.serialization.Codec;
import com.rumin.apocrypha.Apocrypha;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class ModAttachments {
    public ModAttachments() {
    }

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, Apocrypha.MOD_ID);

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Boolean>> SHECHEM_CURSED =
            ATTACHMENT_TYPES.register("shechem_cursed",
                    () -> AttachmentType.builder(() -> false)
                            .sync(ByteBufCodecs.BOOL)
                            .build());
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Integer>> ACCELERATE_PRIORITY =
            ATTACHMENT_TYPES.register("accelerate_priority",
                    () -> AttachmentType.builder(() -> 0)
                            .sync(ByteBufCodecs.INT)
                            .serialize(Codec.INT.fieldOf("accelerate_priority"))
                            .build());
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Long>> ACCELERATE_TARGET =
            ATTACHMENT_TYPES.register("accelerate_target",
                    () -> AttachmentType.builder(() -> 0L)
                            .sync(ByteBufCodecs.LONG)
                            .serialize(Codec.LONG.fieldOf("accelerate_target"))
                            .build());
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Long>> DOOM_TIME =
            ATTACHMENT_TYPES.register("doom_time",
                    () -> AttachmentType.builder(() -> 0L)
                            .sync(ByteBufCodecs.LONG)
                            .serialize(Codec.LONG.fieldOf("doom_time"))
                            .build());
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Boolean>> TELEPORT_INVULNERABILITY =
            ATTACHMENT_TYPES.register("teleport_invulnerability",
                    () -> AttachmentType.builder(() -> false)
                            .sync(ByteBufCodecs.BOOL)
                            .serialize(Codec.BOOL.fieldOf("teleport_invulnerability"))
                            .build());
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Long>> TEMPERANCE_TICKS =
            ATTACHMENT_TYPES.register("temperance_ticks",
                    () -> AttachmentType.builder(() -> 0L)
                            .serialize(Codec.LONG.fieldOf("temperance_ticks"))
                            .build());
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Integer>> REVIVES =
            ATTACHMENT_TYPES.register("revives",
                    () -> AttachmentType.builder(() -> 0)
                            .sync(ByteBufCodecs.INT)
                            .serialize(Codec.INT.fieldOf("revives"))
                            .copyOnDeath()
                            .build());
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Integer>> EXTRA_REVIVE_ANIMATION_ID =
            ATTACHMENT_TYPES.register("extra_revive_animation_id",
                    () -> AttachmentType.builder(() -> 0)
                            .sync(ByteBufCodecs.INT)
                            .build());
    //    该Attachment里存的数字id用于决定额外生命动画展示的贴图，不同数字对应关系见ExtraReviveAnimationId.java

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Integer>> HOLY =
            ATTACHMENT_TYPES.register("holy",
                    () -> AttachmentType.builder(() -> 0)
                            .sync(ByteBufCodecs.INT)
                            .serialize(Codec.INT.fieldOf("holy"))
                            .build());
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<Integer>> VAMPIRE =
            ATTACHMENT_TYPES.register("vampire",
                    () -> AttachmentType.builder(() -> 0)
                            .sync(ByteBufCodecs.INT)
                            .serialize(Codec.INT.fieldOf("vampire"))
                            .build());

    public static void register(IEventBus bus) {
        ATTACHMENT_TYPES.register(bus);
    }
}
