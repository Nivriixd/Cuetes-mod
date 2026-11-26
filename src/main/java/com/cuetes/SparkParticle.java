package com.cuetes;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.Mth;

public class SparkParticle extends TextureSheetParticle {

    /** Mezcla aditiva: los colores se SUMAN, asi brilla como luz y no como papel de color. */
    public static final ParticleRenderType ADDITIVE = new ParticleRenderType() {
        @Override
        public BufferBuilder begin(Tesselator tesselator, TextureManager textureManager) {
            RenderSystem.depthMask(false);
            RenderSystem.setShader(GameRenderer::getParticleShader);
            RenderSystem.setShaderTexture(0, TextureAtlas.LOCATION_PARTICLES);
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
            return tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.PARTICLE);
        }
        @Override public String toString() { return "CUETES_ADDITIVE"; }
    };

    private final int color;
    private final float r0, g0, b0, baseSize;
    private final boolean trail;

    protected SparkParticle(ClientLevel level, double x, double y, double z,
                            double vx, double vy, double vz, SparkOptions o, SpriteSet sprites) {
        super(level, x, y, z, vx, vy, vz);
        // el constructor base le mete ruido a la velocidad: la fijamos otra vez
        this.xd = vx; this.yd = vy; this.zd = vz;
        this.color = o.color();
        this.r0 = ((color >> 16) & 255) / 255f;
        this.g0 = ((color >> 8) & 255) / 255f;
        this.b0 = (color & 255) / 255f;
        this.baseSize = o.size();
        this.quadSize = baseSize;
        this.trail = o.trail();
        this.lifetime = trail ? 45 + random.nextInt(25) : 8 + random.nextInt(8);
        this.friction = 0.91f;   // frenado por el aire: da la forma de "flor" que se abre y se detiene
        this.gravity = trail ? 0.25f : 0.05f;
        this.hasPhysics = false;
        pickSprite(sprites);
        setColor(r0, g0, b0);
    }

    @Override
    public void tick() {
        super.tick();
        if (removed) return;
        float t = age / (float) lifetime;
        float k = t * t;
        // el color se "enfria" hacia naranja ascua conforme muere
        setColor(Mth.lerp(k, r0, 1.0f), Mth.lerp(k, g0, 0.45f), Mth.lerp(k, b0, 0.10f));
        this.alpha = (1f - k) * (0.75f + 0.25f * random.nextFloat()); // parpadeo
        this.quadSize = baseSize * (1f - 0.5f * t);
        if (trail && random.nextFloat() < 0.35f) {
            level.addParticle(new SparkOptions(color, baseSize * 0.6f, false), x, y, z, 0, 0, 0);
        }
    }

    @Override protected int getLightColor(float partialTick) { return 0xF000F0; } // brillo maximo, ignora la luz del mundo
    @Override public ParticleRenderType getRenderType() { return ADDITIVE; }

    public static class Provider implements ParticleProvider<SparkOptions> {
        private final SpriteSet sprites;
        public Provider(SpriteSet sprites) { this.sprites = sprites; }
        @Override
        public Particle createParticle(SparkOptions o, ClientLevel level, double x, double y, double z,
                                       double vx, double vy, double vz) {
            return new SparkParticle(level, x, y, z, vx, vy, vz, o, sprites);
        }
    }
}
