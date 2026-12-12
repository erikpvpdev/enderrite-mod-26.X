package code.erikdev.enderrite.worldgen.biome;

import code.erikdev.enderrite.particle.EnderriteParticles;
import code.erikdev.enderrite.entity.ModEntities;
import net.minecraft.core.HolderGetter;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.attribute.AmbientParticle;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class ModEndBiomes {
    public static Biome endWilds(HolderGetter<PlacedFeature> placedFeatures, HolderGetter<WorldCarver> worldCarvers) {
        MobSpawnSettings.Builder mobBuilder = new MobSpawnSettings.Builder();
        mobBuilder.addSpawn(EntityTypes.ENDERMAN, 15, UniformInt.of(1, 3));
        mobBuilder.addSpawn(ModEntities.END_ZOMBIE.get(), 8, UniformInt.of(1, 2));

        BiomeGenerationSettings.Builder builder = new BiomeGenerationSettings.Builder(placedFeatures, worldCarvers);

        return new Biome.BiomeBuilder()
                .hasPrecipitation(false).temperature(3f).downfall(0f)
                .mobSpawnSettings(mobBuilder.build())
                .generationSettings(builder.build())
                .specialEffects(new BiomeSpecialEffects.Builder().waterColor(0xabab11).build())
                .setAttribute(
                        EnvironmentAttributes.AMBIENT_PARTICLES,
                        AmbientParticle.of(EnderriteParticles.END_WILD_PARTICLE.get(), 0.006f)
                )
                .build();
    }
}
