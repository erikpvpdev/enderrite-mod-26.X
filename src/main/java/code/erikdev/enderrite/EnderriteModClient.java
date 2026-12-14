package code.erikdev.enderrite;

import code.erikdev.enderrite.entity.client.*;
import code.erikdev.enderrite.particle.EnderriteParticles;
import code.erikdev.enderrite.particle.EndSporeParticle;
import code.erikdev.enderrite.particle.EndWildParticle;
import code.erikdev.enderrite.particle.EndWildGlintParticle;
import code.erikdev.enderrite.particle.SporeParticle;
import code.erikdev.enderrite.entity.ModEntities;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = EnderriteMod.MOD_ID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = EnderriteMod.MOD_ID, value = Dist.CLIENT)
public class EnderriteModClient {
    public EnderriteModClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        EnderriteMod.LOGGER.info("HELLO FROM CLIENT SETUP");
        EnderriteMod.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }

    @SubscribeEvent
    public static void registerParticleProviders(
            RegisterParticleProvidersEvent event
    ) {
        event.registerSpriteSet(
                EnderriteParticles.SPORE_PARTICLE.get(),
                SporeParticle.Provider::new
        );
        event.registerSpriteSet(
                EnderriteParticles.END_SPORE_PARTICLE.get(),
                EndSporeParticle.Provider::new
        );
        event.registerSpriteSet(
                EnderriteParticles.END_WILD_PARTICLE.get(),
                EndWildParticle.Provider::new
        );
        event.registerSpriteSet(
                EnderriteParticles.END_WILD_GLINT_PARTICLE.get(),
                EndWildGlintParticle.Provider::new
        );
    }
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.END_ZOMBIE.get(), EndZombieRenderer::new);
        event.registerEntityRenderer(ModEntities.END_BRUTE.get(), EndBruteRenderer::new);
    }


    @SubscribeEvent
    public static void registerEndZombieLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayerLocations.END_ZOMBIE, EndZombieModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayerLocations.END_BRUTE, EndBruteModel::createBodyLayer);
    }
}
