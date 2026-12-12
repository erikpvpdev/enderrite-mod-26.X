package code.erikdev.enderrite;

import code.erikdev.enderrite.block.EnderriteBlocks;
import code.erikdev.enderrite.creativemodetab.EnderriteCreativeModeTab;
import code.erikdev.enderrite.entity.ModEntities;
import code.erikdev.enderrite.item.EnderriteItems;
import code.erikdev.enderrite.particle.EnderriteParticles;
import code.erikdev.enderrite.worldgen.biome.ModBiomes;
import code.erikdev.enderrite.worldgen.biome.ModMaterialRules;
import code.erikdev.enderrite.worldgen.tree.ModFoliagePlacerTypes;
import code.erikdev.enderrite.worldgen.tree.ModTrunkPlacerTypes;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import terrablender.api.MaterialRuleManager;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(EnderriteMod.MOD_ID)
public class EnderriteMod {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "enderrite";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    public EnderriteMod(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(ModEntities::registerAttributes);
        modEventBus.addListener(ModEntities::registerSpawnPlacements);
        NeoForge.EVENT_BUS.register(this);

        EnderriteItems.register(modEventBus);
        EnderriteBlocks.register(modEventBus);
        ModEntities.register(modEventBus);

        EnderriteCreativeModeTab.register(modEventBus);
        EnderriteParticles.PARTICLE_TYPES.register(modEventBus);

        ModTrunkPlacerTypes.register(modEventBus);
        ModFoliagePlacerTypes.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.SYNCED, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ModBiomes.registerBiomes();

            MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.END, MOD_ID, ModMaterialRules::makeModEndRules);
        });
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }
}
