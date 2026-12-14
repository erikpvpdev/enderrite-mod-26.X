package code.erikdev.enderrite.block.custom;

import code.erikdev.enderrite.particle.EnderriteParticles;
import net.minecraft.world.level.block.TorchBlock;

public class EndTorchBlock extends TorchBlock {
    public EndTorchBlock(Properties properties) {
        super(EnderriteParticles.SPORE_PARTICLE.get(), properties);
    }
}
