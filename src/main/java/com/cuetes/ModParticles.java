package com.cuetes;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLES =
        DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, Cuetes.MODID);

    public static final DeferredHolder<ParticleType<?>, ParticleType<SparkOptions>> SPARK =
        PARTICLES.register("spark", SparkType::new);

    public static class SparkType extends ParticleType<SparkOptions> {
        public SparkType() { super(true); } // true = se ve aunque el jugador baje el limite de particulas
        @Override public MapCodec<SparkOptions> codec() { return SparkOptions.CODEC; }
        @Override public StreamCodec<? super RegistryFriendlyByteBuf, SparkOptions> streamCodec() { return SparkOptions.STREAM_CODEC; }
    }
}
