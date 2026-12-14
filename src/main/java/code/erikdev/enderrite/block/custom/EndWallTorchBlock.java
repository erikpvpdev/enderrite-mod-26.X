package code.erikdev.enderrite.block.custom;

import code.erikdev.enderrite.particle.EnderriteParticles;
import net.minecraft.world.level.block.WallTorchBlock;

public class EndWallTorchBlock extends WallTorchBlock {
    public EndWallTorchBlock(Properties properties) {
        super(EnderriteParticles.SPORE_PARTICLE.get(), properties);
    }
}
