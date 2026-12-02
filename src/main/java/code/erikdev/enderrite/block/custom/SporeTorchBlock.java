package code.erikdev.enderrite.block.custom;

import code.erikdev.enderrite.particle.EnderriteParticles;
import net.minecraft.world.level.block.TorchBlock;

public class SporeTorchBlock extends TorchBlock {

    public SporeTorchBlock(Properties properties) {
        super(
                EnderriteParticles.SPORE_PARTICLE.get(),
                properties
        );
    }
}