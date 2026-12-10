package code.erikdev.enderrite.worldgen;

import code.erikdev.enderrite.EnderriteMod;
import code.erikdev.enderrite.block.EnderriteBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.OrePlacements;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.ArrayList;
import java.util.List;

public class ModPlacedFeatures {
    public static final ResourceKey<PlacedFeature> END_AZURITE_ORE_PLACED_KEY = registerKey("end_azurite_ore_placed");

    public static final ResourceKey<PlacedFeature> CHORUSWOOD_SMALL_PLACED_KEY = registerKey("choruswood_small_placed");
    public static final ResourceKey<PlacedFeature> CHORUSWOOD_PLACED_KEY = registerKey("choruswood_placed");
    public static final ResourceKey<PlacedFeature> END_WILDS_GRASS_PLACED_KEY = registerKey("end_wilds_grass_placed");
    public static final ResourceKey<PlacedFeature> END_WILDS_END_SPORE_PLACED_KEY = registerKey("end_wilds_end_spore_placed");
    public static final ResourceKey<PlacedFeature> END_WILDS_CHORUS_ROOTS_PLACED_KEY = registerKey("end_wilds_chorus_roots_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.FEATURE);

        register(context, END_AZURITE_ORE_PLACED_KEY, configuredFeatures.getOrThrow(ModFeatures.END_AZURITE_ORE_KEY),
                OrePlacements.rareOrePlacement(10,
                        HeightRangePlacement.triangle(VerticalAnchor.absolute(0), VerticalAnchor.absolute(80))));

        register(
                context,
                END_WILDS_GRASS_PLACED_KEY,
                configuredFeatures.getOrThrow(ModFeatures.END_WILDS_GRASS_KEY),
                plantPlacement(CountPlacement.of(12), EnderriteBlocks.GRASS.get())
        );

        register(
                context,
                END_WILDS_END_SPORE_PLACED_KEY,
                configuredFeatures.getOrThrow(ModFeatures.END_WILDS_END_SPORE_KEY),
                plantPlacement(CountPlacement.of(3), EnderriteBlocks.END_SPORE.get())
        );

        register(
                context,
                END_WILDS_CHORUS_ROOTS_PLACED_KEY,
                configuredFeatures.getOrThrow(ModFeatures.END_WILDS_CHORUS_ROOTS_KEY),
                plantPlacement(CountPlacement.of(5), EnderriteBlocks.CHORUS_ROOTS.get())
        );

        register(
                context,
                CHORUSWOOD_PLACED_KEY,
                configuredFeatures.getOrThrow(ModFeatures.CHORUS_WOOD_KEY),
                bigChoruswoodPlacement(
                        PlacementUtils.countExtra(0, 0.1f, 1)
                )
        );

        register(
                context,
                CHORUSWOOD_SMALL_PLACED_KEY,
                configuredFeatures.getOrThrow(ModFeatures.CHORUS_WOOD_SMALL_KEY),
                smallChoruswoodPlacement(
                        PlacementUtils.countExtra(3, 0.1f, 1)
                )
        );    }

    private static List<PlacementModifier> smallChoruswoodPlacement(
            PlacementModifier frequency
    ) {
        return addTreeFilter(
                frequency,
                BlockPredicate.allOf(
                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                        noExistingTree(0, 0)
                )
        );
    }

    private static List<PlacementModifier> bigChoruswoodPlacement(
            PlacementModifier frequency
    ) {
        return addTreeFilter(
                frequency,
                BlockPredicate.allOf(
                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                        noExistingTree(0, 0),
                        noExistingTree(1, 0),
                        noExistingTree(0, 1),
                        noExistingTree(1, 1)
                )
        );
    }

    private static List<PlacementModifier> plantPlacement(
            PlacementModifier frequency,
            Block plant
    ) {
        return List.of(
                frequency,
                InSquarePlacement.spread(),
                HeightmapPlacement.onHeightmap(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES),
                BiomeFilter.biome(),
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.allOf(
                                BlockPredicate.ONLY_IN_AIR_PREDICATE,
                                BlockPredicate.wouldSurvive(plant)
                        )
                )
        );
    }

    private static List<PlacementModifier> addTreeFilter(
            PlacementModifier frequency,
            BlockPredicate predicate
    ) {
        List<PlacementModifier> modifiers = new ArrayList<>(
                VegetationPlacements.treePlacement(frequency)
        );

        modifiers.add(
                BlockPredicateFilter.forPredicate(predicate)
        );

        return List.copyOf(modifiers);
    }

    private static BlockPredicate noExistingTree(int x, int z) {
        return BlockPredicate.not(
                BlockPredicate.matchesBlocks(
                        new Vec3i(x, -1, z),
                        List.of(
                                EnderriteBlocks.CHORUS_LOG.get(),
                                EnderriteBlocks.CHORUS_LEAVES.get()
                        )
                )
        );
    }


    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
                                 Holder<Feature> configuration, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
