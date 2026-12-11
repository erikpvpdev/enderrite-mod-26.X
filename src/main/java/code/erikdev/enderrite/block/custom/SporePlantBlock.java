package code.erikdev.enderrite.block.custom;

import code.erikdev.enderrite.particle.EnderriteParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class SporePlantBlock extends ShortDryGrassBlock {
    private final float particleChance;

    public SporePlantBlock(Properties properties, float particleChance) {
        super(properties);
        this.particleChance = particleChance;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextFloat() >= this.particleChance) {
            return;
        }

        double x = pos.getX() + 0.5D + (random.nextDouble() - 0.5D) * 0.25D;
        double y = pos.getY() + 0.65D + random.nextDouble() * 0.25D;
        double z = pos.getZ() + 0.5D + (random.nextDouble() - 0.5D) * 0.25D;

        double xd = (random.nextDouble() - 0.5D) * 0.006D;
        double yd = -0.003D - random.nextDouble() * 0.01D;
        double zd = (random.nextDouble() - 0.5D) * 0.006D;

        level.addParticle(
                EnderriteParticles.END_SPORE_PARTICLE.get(),
                x,
                y,
                z,
                xd,
                yd,
                zd
        );
    }
}
