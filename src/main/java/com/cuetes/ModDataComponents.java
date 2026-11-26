package com.cuetes;

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Datos que viajan "pegados" al ItemStack: asi un mismo item puede ser de muchos colores. */
public class ModDataComponents {
    public static final DeferredRegister<DataComponentType<?>> COMPONENTS =
        DeferredRegister.create(BuiltInRegistries.DATA_COMPONENT_TYPE, Cuetes.MODID);

    /** Color RGB del cuete (0xRRGGBB). */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> COLOR =
        COMPONENTS.register("color", () -> DataComponentType.<Integer>builder()
            .persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT).build());

    /** Ticks que lleva quemandose (para la varita y el cuete pequeno). */
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> BURN_TICKS =
        COMPONENTS.register("burn_ticks", () -> DataComponentType.<Integer>builder()
            .persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT).build());
}
