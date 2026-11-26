package com.cuetes;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** Solo cliente: aqui viven los PATRONES de explosion. Agregar uno = agregar un metodo. */
public class ClientBurst {
    private static final float GOLDEN = (float) (Math.PI * (3 - Math.sqrt(5)));

    public static void handle(BurstPayload p, IPayloadContext ctx) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) return;
        RandomSource rnd = level.random;

        // destello blanco central
        for (int i = 0; i < 4; i++) {
            level.addAlwaysVisibleParticle(new SparkOptions(0xFFFFFF, 3.5f, false), p.x(), p.y(), p.z(), 0, 0, 0);
        }
        switch (p.pattern()) {
            case 1 -> ring(level, rnd, p);
            default -> sphere(level, rnd, p);
        }
    }

    /** Esfera uniforme (espiral de Fibonacci): la clasica peonia. */
    private static void sphere(ClientLevel level, RandomSource rnd, BurstPayload p) {
        int n = 320;
        for (int i = 0; i < n; i++) {
            float y = 1f - 2f * (i + 0.5f) / n;
            float r = Mth.sqrt(1f - y * y);
            float th = GOLDEN * i;
            float s = p.speed() * (0.92f + rnd.nextFloat() * 0.16f);
            level.addAlwaysVisibleParticle(new SparkOptions(p.color(), 0.18f, true),
                p.x(), p.y(), p.z(), Mth.cos(th) * r * s, y * s, Mth.sin(th) * r * s);
        }
    }

    /** Anillo horizontal. */
    private static void ring(ClientLevel level, RandomSource rnd, BurstPayload p) {
        int n = 120;
        for (int i = 0; i < n; i++) {
            float a = Mth.TWO_PI * i / n;
            float s = p.speed() * (0.95f + rnd.nextFloat() * 0.1f);
            level.addAlwaysVisibleParticle(new SparkOptions(p.color(), 0.2f, true),
                p.x(), p.y(), p.z(), Mth.cos(a) * s, (rnd.nextFloat() - 0.5f) * 0.05f, Mth.sin(a) * s);
        }
    }
}
