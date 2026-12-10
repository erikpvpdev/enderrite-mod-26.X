package code.erikdev.enderrite.worldgen;

import code.erikdev.enderrite.EnderriteMod;
import code.erikdev.enderrite.block.EnderriteBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.MegaJungleTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.MegaJungleFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;

public class ModFeatures {

    public static final ResourceKey<Feature> END_AZURITE_ORE_KEY =
            registerKey("end_azurite_ore");

    public static final ResourceKey<Feature> CHORUS_WOOD_KEY =
            registerKey("chorus_wood_ore");

    public static final ResourceKey<Feature> CHORUS_WOOD_SMALL_KEY =
            registerKey("chorus_wood_small");

    public static final ResourceKey<Feature> END_WILDS_GRASS_KEY =
            registerKey("end_wilds_grass");

    public static final ResourceKey<Feature> END_WILDS_END_SPORE_KEY =
            registerKey("end_wilds_end_spore");

    public static final ResourceKey<Feature> END_WILDS_CHORUS_ROOTS_KEY =
            registerKey("end_wilds_chorus_roots");

    public static void bootstrap(BootstrapContext<Feature> context) {

        RuleTest endReplaceables = new BlockMatchTest(Blocks.END_STONE);

        context.register(
                END_AZURITE_ORE_KEY,
                new OreFeature(
                        endReplaceables,
                        EnderriteBlocks.ENDERRITE_ORE.get().defaultBlockState(),
                        6
                )
        );

        context.register(CHORUS_WOOD_KEY, new TreeFeature.Builder(

                BlockStateProvider.of(EnderriteBlocks.CHORUS_LOG.get()),

                new MegaJungleTrunkPlacer(18, 6, 8),

                BlockStateProvider.of(EnderriteBlocks.CHORUS_LEAVES.get()),

                new MegaJungleFoliagePlacer(
                        ConstantInt.of(3),
                        ConstantInt.of(0),
                        2
                ),

                new TwoLayersFeatureSize(1, 0, 2),

                BlockStateProvider.holderOf(EnderriteBlocks.END_GRASS.get())

        ).build());

        context.register(CHORUS_WOOD_SMALL_KEY, new TreeFeature.Builder(

                BlockStateProvider.of(EnderriteBlocks.CHORUS_LOG.get()),

                new StraightTrunkPlacer(7, 2, 3),

                BlockStateProvider.of(EnderriteBlocks.CHORUS_LEAVES.get()),

                new BlobFoliagePlacer(
                        ConstantInt.of(2),
                        ConstantInt.of(0),
                        2
                ),

                new TwoLayersFeatureSize(1, 0, 2),

                BlockStateProvider.holderOf(EnderriteBlocks.END_GRASS.get())

        ).build());

        context.register(
                END_WILDS_GRASS_KEY,
                new SimpleBlockFeature(BlockStateProvider.of(EnderriteBlocks.GRASS.get()))
        );

        context.register(
                END_WILDS_END_SPORE_KEY,
                new SimpleBlockFeature(BlockStateProvider.of(EnderriteBlocks.END_SPORE.get()))
        );

        context.register(
                END_WILDS_CHORUS_ROOTS_KEY,
                new SimpleBlockFeature(BlockStateProvider.of(EnderriteBlocks.CHORUS_ROOTS.get()))
        );
    }

    public static ResourceKey<Feature> registerKey(String name) {
        return ResourceKey.create(
                Registries.FEATURE,
                Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, name)
        );
    }
}
