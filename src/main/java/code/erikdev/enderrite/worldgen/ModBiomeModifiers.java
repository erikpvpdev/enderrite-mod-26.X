package code.erikdev.enderrite.worldgen;

import code.erikdev.enderrite.EnderriteMod;
import code.erikdev.enderrite.worldgen.biome.ModBiomes;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModBiomeModifiers {
    public static final ResourceKey<BiomeModifier> ADD_END_AZURITE_ORE = registerKey("add_end_azurite_ore");

    public static final ResourceKey<BiomeModifier> ADD_TREE_CHORUSWOOD = registerKey("add_tree_choruswood");

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        var biomes = context.lookup(Registries.BIOME);

        context.register(ADD_END_AZURITE_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_END),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.END_AZURITE_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES));

        context.register(ADD_TREE_CHORUSWOOD,
                new BiomeModifiers.AddFeaturesBiomeModifier(
                        HolderSet.direct(
                                biomes.getOrThrow(ModBiomes.END_WILDS)
                        ),
                        HolderSet.direct(
                                placedFeatures.getOrThrow(ModPlacedFeatures.CHORUSWOOD_SMALL_PLACED_KEY),
                                placedFeatures.getOrThrow(ModPlacedFeatures.CHORUSWOOD_PLACED_KEY),
                                placedFeatures.getOrThrow(ModPlacedFeatures.END_WILDS_GRASS_PLACED_KEY),
                                placedFeatures.getOrThrow(ModPlacedFeatures.END_WILDS_CHORUS_ROOTS_PLACED_KEY),
                                placedFeatures.getOrThrow(ModPlacedFeatures.END_WILDS_END_SPORE_PLACED_KEY)
                        ),
                        GenerationStep.Decoration.VEGETAL_DECORATION
                )
        );

    }
    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, name));
    }
}
