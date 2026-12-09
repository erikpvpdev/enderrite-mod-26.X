package code.erikdev.enderrite.worldgen.biome;

import code.erikdev.enderrite.block.EnderriteBlocks;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.material.MaterialRules;
import net.minecraft.world.level.levelgen.material.condition.MaterialCondition;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;

public class ModMaterialRules {

    private static final MaterialRule END_GRASS =
            makeStateRule(EnderriteBlocks.END_GRASS.get());

    private static final MaterialRule END_STONE =
            makeStateRule(Blocks.END_STONE);
    private static final MaterialCondition ON_FLOOR =
            MaterialRules.stoneDepthCheck(0, false,
                    net.minecraft.world.level.levelgen.placement.CaveSurface.FLOOR);

    public static MaterialRule makeModEndRules(RegistryAccess registryAccess) {
        return MaterialRules.sequence(
                MaterialRules.ifTrue(
                        MaterialRules.isBiome(
                                registryAccess.lookupOrThrow(Registries.BIOME),
                                ModBiomes.END_WILDS
                        ),
                        MaterialRules.sequence(
                                MaterialRules.ifTrue(ON_FLOOR, END_GRASS),
                                END_STONE
                        )
                )
        );
    }

    private static MaterialRule makeStateRule(Block block) {
        return MaterialRules.state(block.defaultBlockState());
    }
}