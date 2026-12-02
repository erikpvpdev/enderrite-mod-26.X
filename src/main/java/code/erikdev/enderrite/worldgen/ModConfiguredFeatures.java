package code.erikdev.enderrite.worldgen;

import code.erikdev.enderrite.EnderriteMod;
import code.erikdev.enderrite.block.EnderriteBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
public class ModConfiguredFeatures {
    public static final ResourceKey<Feature> END_AZURITE_ORE_KEY = registerKey("end_azurite_ore");


    public static void bootstrap(BootstrapContext<Feature> context) {
        RuleTest endReplaceables = new BlockMatchTest(Blocks.END_STONE);

        context.register(END_AZURITE_ORE_KEY, new OreFeature(endReplaceables,
                EnderriteBlocks.ENDERRITE_ORE.get().defaultBlockState(), 6));

    }

    public static ResourceKey<Feature> registerKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, name));
    }

}