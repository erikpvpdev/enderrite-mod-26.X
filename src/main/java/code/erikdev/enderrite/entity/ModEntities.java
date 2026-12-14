package code.erikdev.enderrite.entity;

import code.erikdev.enderrite.EnderriteMod;
import code.erikdev.enderrite.entity.custom.EndBruteEntity;
import code.erikdev.enderrite.entity.custom.EndZombieEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEntities {
    public static final DeferredRegister.Entities ENTITY_TYPES = DeferredRegister.createEntities(EnderriteMod.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<EndZombieEntity>> END_ZOMBIE =
            ENTITY_TYPES.registerEntityType(
                    "end_zombie",
                    EndZombieEntity::new,
                    MobCategory.MONSTER,
                    builder -> builder.sized(0.6F, 1.95F).clientTrackingRange(8)
            );

    public static final DeferredHolder<EntityType<?>, EntityType<EndBruteEntity>> END_BRUTE =
            ENTITY_TYPES.registerEntityType(
                    "end_brute",
                    EndBruteEntity::new,
                    MobCategory.MONSTER,
                    builder -> builder.sized(0.6F, 1.95F).clientTrackingRange(8)
            );

    private ModEntities() {
    }

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }

    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(END_ZOMBIE.get(), EndZombieEntity.createAttributes().build());
        event.put(END_BRUTE.get(), EndBruteEntity.createAttributes().build());
    }

    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(
                END_ZOMBIE.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, level, reason, pos, random) -> Monster.checkMonsterSpawnRules(type, level, reason, pos, random),
                RegisterSpawnPlacementsEvent.Operation.OR
        );
        event.register(
                END_BRUTE.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, level, reason, pos, random) -> Monster.checkMonsterSpawnRules(type, level, reason, pos, random),
                RegisterSpawnPlacementsEvent.Operation.OR
        );
    }
}
