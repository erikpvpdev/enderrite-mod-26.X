package code.erikdev.enderrite.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class EndWildGlintParticle extends SingleQuadParticle {
    private final SpriteSet sprites;

    protected EndWildGlintParticle(
            ClientLevel level,
            double x,
            double y,
            double z,
            double xd,
            double yd,
            double zd,
            SpriteSet sprites
    ) {
        super(level, x, y, z, sprites.first());
        this.sprites = sprites;
        this.xd = xd;
        this.yd = yd;
        this.zd = zd;
        this.gravity = -0.0015F;
        this.friction = 0.97F;
        this.hasPhysics = false;
        this.lifetime = 35 + this.random.nextInt(30);
        this.quadSize = 0.045F + this.random.nextFloat() * 0.035F;
        this.setColor(1.0F, 1.0F, 1.0F);
        this.setAlpha(0.9F);
    }

    @Override
    public void tick() {
        super.tick();
        this.xd += (this.random.nextDouble() - 0.5D) * 0.0015D;
        this.zd += (this.random.nextDouble() - 0.5D) * 0.0015D;
        this.setSpriteFromAge(this.sprites);
    }

    public int getLightColor(float partialTick) {
        return 0xF000F0;
    }

    @Override
    protected Layer getLayer() {
        return Layer.TRANSLUCENT;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(
                SimpleParticleType type,
                ClientLevel level,
                double x,
                double y,
                double z,
                double xd,
                double yd,
                double zd,
                RandomSource random
        ) {
            return new EndWildGlintParticle(level, x, y, z, xd, yd, zd, this.sprites);
        }
    }
}
