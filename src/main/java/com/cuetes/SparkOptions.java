package com.cuetes;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

/** color RGB, tamano, y si deja estela (trail=true: vive mas y suelta chispas; false: destello corto). */
public record SparkOptions(int color, float size, boolean trail) implements ParticleOptions {
    public static final MapCodec<SparkOptions> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
        Codec.INT.fieldOf("color").forGetter(SparkOptions::color),
        Codec.FLOAT.fieldOf("size").forGetter(SparkOptions::size),
        Codec.BOOL.fieldOf("trail").forGetter(SparkOptions::trail)
    ).apply(i, SparkOptions::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, SparkOptions> STREAM_CODEC = StreamCodec.composite(
        ByteBufCodecs.INT, SparkOptions::color,
        ByteBufCodecs.FLOAT, SparkOptions::size,
        ByteBufCodecs.BOOL, SparkOptions::trail,
        SparkOptions::new);

    @Override public ParticleType<?> getType() { return ModParticles.SPARK.get(); }
}
