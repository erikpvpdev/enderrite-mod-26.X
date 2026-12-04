package code.erikdev.enderrite.worldgen;

import code.erikdev.enderrite.EnderriteMod;
import code.erikdev.enderrite.block.EnderriteBlocks;
import code.erikdev.enderrite.worldgen.tree.InvertedPyramidFoliagePlacer;
import code.erikdev.enderrite.worldgen.tree.SpiralTrunkPlacer;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;

public class ModFeatures {
    public static final ResourceKey<Feature> END_AZURITE_ORE_KEY = registerKey("end_azurite_ore");

    public static final ResourceKey<Feature> CHORUS_WOOD_KEY = registerKey("chorus_wood_ore");
    public static void bootstrap(BootstrapContext<Feature> context) {
        RuleTest endReplaceables = new BlockMatchTest(Blocks.END_STONE);

        context.register(END_AZURITE_ORE_KEY, new OreFeature(endReplaceables,
                EnderriteBlocks.ENDERRITE_ORE.get().defaultBlockState(), 6));

        context.register(CHORUS_WOOD_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(EnderriteBlocks.CHORUS_LOG.get()),
                new SpiralTrunkPlacer(4, 3, 4),
                //new ForkingTrunkPlacer(4, 3, 4),

                BlockStateProvider.of(EnderriteBlocks.CHORUS_LEAVES.get()),
                new InvertedPyramidFoliagePlacer(ConstantInt.of(1), ConstantInt.of(1), 3),
                // new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(3), 3),

                new TwoLayersFeatureSize(1, 0, 2),
                BlockStateProvider.holderOf(Blocks.DIRT)).build());

}
    public static ResourceKey<Feature> registerKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, name));
    }
}