package code.erikdev.enderrite.worldgen.biome;

import code.erikdev.enderrite.EnderriteMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import terrablender.api.EndBiomeRegistry;

public class ModBiomes {
    public static final ResourceKey<Biome> END_WILDS = registerBiomeKey("end_wilds");

    public static void registerBiomes() {

        EndBiomeRegistry.registerHighlandsBiome(END_WILDS, 20);
    }

    public static void bootstrap(BootstrapContext<Biome> context) {
        var carvers = context.lookup(Registries.CARVER);
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);

        register(context, END_WILDS, ModEndBiomes.endWilds(placedFeatures, carvers));
    }

    private static void register(BootstrapContext<Biome> context, ResourceKey<Biome> key, Biome biome) {
        context.register(key, biome);
    }

    private static ResourceKey<Biome> registerBiomeKey(String name) {
        return ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, name));
    }
}
