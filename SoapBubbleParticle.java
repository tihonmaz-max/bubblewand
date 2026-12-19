package com.example.bubblewand.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleFactory;
import net.minecraft.client.particle.ParticleTextureSheet;
import net.minecraft.client.particle.SpriteBillboardParticle;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;

@Environment(EnvType.CLIENT)
public class SoapBubbleParticle extends SpriteBillboardParticle {
    private final float wobbleSeed;

    protected SoapBubbleParticle(ClientWorld world, double x, double y, double z,
                                 double vx, double vy, double vz, SpriteProvider sprites) {
        super(world, x, y, z);
        this.setSprite(sprites);
        this.velocityX = vx;
        this.velocityY = vy;
        this.velocityZ = vz;
        this.velocityMultiplier = 0.92F;
        this.gravityStrength = -0.003F; // слегка всплывают вверх
        this.collidesWithWorld = true;
        this.maxAge = 50 + this.random.nextInt(40);
        this.scale = 0.08F + this.random.nextFloat() * 0.14F;
        this.alpha = 0.9F;
        this.wobbleSeed = this.random.nextFloat() * 6.28F;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.dead) {
            return;
        }

        // покачивание из стороны в сторону
        this.velocityX += Math.sin((this.age + wobbleSeed) * 0.3) * 0.002;
        this.velocityZ += Math.cos((this.age + wobbleSeed) * 0.3) * 0.002;

        // затухание перед лопаньем
        int fade = 10;
        if (this.age > this.maxAge - fade) {
            this.alpha = 0.9F * (this.maxAge - this.age) / (float) fade;
        }

        // лопается при столкновении
        if (this.onGround || (this.velocityX == 0 && this.velocityY == 0 && this.velocityZ == 0 && this.age > 3)) {
            this.markDead();
        }
    }

    @Override
    public void markDead() {
        if (!this.dead) {
            this.world.addParticle(ParticleTypes.BUBBLE_POP, this.x, this.y, this.z, 0, 0, 0);
        }
        super.markDead();
    }

    @Override
    public ParticleTextureSheet getType() {
        return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Environment(EnvType.CLIENT)
    public static class Factory implements ParticleFactory<SimpleParticleType> {
        private final SpriteProvider sprites;

        public Factory(SpriteProvider sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientWorld world,
                                       double x, double y, double z,
                                       double vx, double vy, double vz) {
            return new SoapBubbleParticle(world, x, y, z, vx, vy, vz, sprites);
        }
    }
}
