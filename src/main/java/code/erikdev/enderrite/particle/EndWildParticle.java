package code.erikdev.enderrite.particle;

import code.erikdev.enderrite.worldgen.biome.ModBiomes;
import net.minecraft.core.BlockPos;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class EndWildParticle extends SingleQuadParticle {
    private final SpriteSet sprites;

    protected EndWildParticle(ClientLevel level, double x, double y, double z, SpriteSet sprites) {
        super(level, x, y, z, sprites.first());
        this.sprites = sprites;
        this.gravity = -0.001F;
        this.friction = 0.98F;
        this.hasPhysics = false;
        this.lifetime = 80 + this.random.nextInt(60);
        this.quadSize = 0.035F + this.random.nextFloat() * 0.04F;
        this.xd = (this.random.nextDouble() - 0.5D) * 0.006D;
        this.yd = 0.001D + this.random.nextDouble() * 0.004D;
        this.zd = (this.random.nextDouble() - 0.5D) * 0.006D;
        this.setColor(0.55F, 0.82F, 0.95F);
        this.setAlpha(0.65F);
    }

    @Override
    public void tick() {
        super.tick();
        this.xd += (this.random.nextDouble() - 0.5D) * 0.0015D;
        this.zd += (this.random.nextDouble() - 0.5D) * 0.0015D;
        this.setSpriteFromAge(this.sprites);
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
            if (level.getBiome(BlockPos.containing(x, y, z)).is(ModBiomes.END_WILDS)
                    && random.nextFloat() < 0.45F) {
                double sparkleX = x + (random.nextDouble() - 0.5D) * 0.6D;
                double sparkleY = y + (random.nextDouble() - 0.5D) * 0.4D;
                double sparkleZ = z + (random.nextDouble() - 0.5D) * 0.6D;
                double sparkleXd = (random.nextDouble() - 0.5D) * 0.003D;
                double sparkleYd = 0.001D + random.nextDouble() * 0.002D;
                double sparkleZd = (random.nextDouble() - 0.5D) * 0.003D;
                level.addParticle(
                        EnderriteParticles.END_WILD_GLINT_PARTICLE.get(),
                        sparkleX,
                        sparkleY,
                        sparkleZ,
                        sparkleXd,
                        sparkleYd,
                        sparkleZd
                );
            }

            return new EndWildParticle(level, x, y, z, this.sprites);
        }
    }
}
