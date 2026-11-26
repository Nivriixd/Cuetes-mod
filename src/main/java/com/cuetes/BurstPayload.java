package com.cuetes;

import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import io.netty.buffer.ByteBuf;

/** Servidor -> clientes: "revienta un cuete aqui". El cliente genera las particulas. */
public record BurstPayload(double x, double y, double z, int pattern, int color, float speed)
        implements CustomPacketPayload {

    public static final Type<BurstPayload> TYPE =
        new Type<>(ResourceLocation.fromNamespaceAndPath(Cuetes.MODID, "burst"));

    public static final StreamCodec<ByteBuf, BurstPayload> CODEC = StreamCodec.composite(
        ByteBufCodecs.DOUBLE, BurstPayload::x,
        ByteBufCodecs.DOUBLE, BurstPayload::y,
        ByteBufCodecs.DOUBLE, BurstPayload::z,
        ByteBufCodecs.INT, BurstPayload::pattern,
        ByteBufCodecs.INT, BurstPayload::color,
        ByteBufCodecs.FLOAT, BurstPayload::speed,
        BurstPayload::new);

    @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
