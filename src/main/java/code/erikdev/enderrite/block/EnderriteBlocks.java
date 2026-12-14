package code.erikdev.enderrite.block;

import code.erikdev.enderrite.EnderriteMod;
import code.erikdev.enderrite.block.custom.*;
import code.erikdev.enderrite.block.custom.ShortDryGrassBlock;
import code.erikdev.enderrite.item.EnderriteItems;
import code.erikdev.enderrite.worldgen.tree.ModTreeGrowers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class EnderriteBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(EnderriteMod.MOD_ID);

    static {
        BLOCKS.addAlias(Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, "spore_lantern"), Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, "end_lantern"));
        BLOCKS.addAlias(Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, "spore_torch"), Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, "end_torch"));
        BLOCKS.addAlias(Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, "spore_wall_torch"), Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, "end_wall_torch"));
    }

    public static final DeferredBlock<Block> ENDERRITE_BLOCK = registerBlock("enderrite_block",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK)));
    public static final DeferredBlock<Block> RAW_ENDERRITE_BLOCK = registerBlock("raw_enderrite_block",
            properties -> new Block(properties.strength(4f)
                    .requiresCorrectToolForDrops().sound(SoundType.ANCIENT_DEBRIS)));

    public static final DeferredBlock<Block> ENDERRITE_ORE = registerBlock("enderrite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 4), properties.strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<Block> LIBRARIAN_TOME = registerBlock("librarian_tome",
            properties -> new Block(properties.strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> CRACKED_END_STONE_BRICKS = registerBlock("cracked_end_stone_bricks",
            properties -> new Block(properties.strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<Block> CHISELED_END_STONE_BRICKS = registerBlock("chiseled_end_stone_bricks",
            properties -> new Block(properties.strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<Block> END_SLUDGE = registerBlock("end_sludge",
            properties -> new Block(properties.strength(0.8F)
                    .requiresCorrectToolForDrops().sound(SoundType.MUD)));
    public static final DeferredBlock<Block> END_SLUDGE_BRICKS = registerBlock("end_sludge_bricks",
            properties -> new Block(properties.strength(2.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> PACKED_END_SLUDGE = registerBlock("packed_end_sludge",
            properties -> new Block(properties.strength(1.5F)
                    .requiresCorrectToolForDrops().sound(SoundType.PACKED_MUD)));
    public static final DeferredBlock<Block> END_SLUDGE_BRICK_STAIRS = registerBlock("end_sludge_brick_stairs",
            properties -> new StairBlock(END_SLUDGE_BRICKS.get().defaultBlockState(), properties
                    .strength(2.0F).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> END_SLUDGE_BRICK_SLAB = registerBlock("end_sludge_brick_slab",
            properties -> new SlabBlock(properties.strength(2.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> END_SLUDGE_BRICK_WALL = registerBlock("end_sludge_brick_wall",
            properties -> new WallBlock(properties.strength(2.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<Block> END_STONE_PILLARS = registerBlock("end_stone_pillar",
            properties -> new RotatedPillarBlock(properties.strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));

    public static final DeferredBlock<Block> CHORUS_LOG = registerBlock("chorus_log",
            properties -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS)
                    .strength(2f).sound(SoundType.CHERRY_WOOD).ignitedByLava()));
    public static final DeferredBlock<Block> CHORUS_WOOD = registerBlock("chorus_wood",
            properties -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS)
                    .strength(2f).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    public static final DeferredBlock<Block> STRIPPED_CHORUS_LOG = registerBlock("stripped_chorus_log",
            properties -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS)
                    .strength(2f).sound(SoundType.CHERRY_WOOD).ignitedByLava()));
    public static final DeferredBlock<Block> STRIPPED_CHORUS_WOOD = registerBlock("stripped_chorus_wood",
            properties -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS)
                    .strength(2f).sound(SoundType.CHERRY_WOOD).ignitedByLava()));


    public static final DeferredBlock<Block> CHORUS_PLANKS = registerBlock("chorus_planks",
            properties -> new Block(properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava()) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 20;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            });
    public static final DeferredBlock<Block> CHORUS_LEAVES = registerBlock("chorus_leaves",
            properties -> new UntintedParticleLeavesBlock(0.01f, ParticleTypes.CHERRY_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(),
                    properties.mapColor(MapColor.METAL).strength(0.2F).randomTicks().sound(SoundType.GRASS)
                            .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).ignitedByLava().pushReaction(PushReaction.POPPED)) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 60;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 30;
                }
            });

    public static final DeferredBlock<Block> CHORUS_STAIRS = registerBlock("chorus_stairs",
            properties -> new StairBlock(EnderriteBlocks.CHORUS_PLANKS.get().defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> CHORUS_SLAB = registerBlock("chorus_slab",
            properties -> new SlabBlock(properties.strength(3f)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> CHORUS_PRESSURE_PLATE = registerBlock("chorus_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.CHERRY, properties
                    .mapColor(MapColor.COLOR_BLUE).forceSolidOn().instrument(NoteBlockInstrument.BASS)
                    .requiresCorrectToolForDrops().noCollision().strength(0.5F).pushReaction(PushReaction.POPPED)));
    public static final DeferredBlock<Block> CHORUS_BUTTON = registerBlock("chorus_button",
            properties -> new ButtonBlock(BlockSetType.CHERRY, 20, properties
                    .noCollision().strength(0.5F).pushReaction(PushReaction.POPPED)));

    public static final DeferredBlock<Block> CHORUS_FENCE = registerBlock("chorus_fence",
            properties -> new FenceBlock(properties.strength(2F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> CHORUS_FENCE_GATE = registerBlock("chorus_fence_gate",
            properties -> new FenceGateBlock(WoodType.CHERRY, properties.strength(2F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> CHORUS_DOOR = registerBlock("chorus_door",
            properties -> new DoorBlock(BlockSetType.CHERRY, properties.strength(2F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion()));
    public static final DeferredBlock<Block> CHORUS_TRAPDOOR = registerBlock("chorus_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.CHERRY, properties.strength(2F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion()));

    public static final DeferredBlock<Block> END_GRASS = registerBlock(
            "end_grass",
            properties -> new EnderriteEndGrassBlock(
                    properties.strength(0.6F).sound(SoundType.GRASS)
            )
    );

    public static final DeferredBlock<Block> END_SOIL = registerBlock(
            "end_soil",
            properties -> new Block(properties.mapColor(MapColor.COLOR_PURPLE)
                    .strength(0.6F).sound(SoundType.SOUL_SAND))
    );

    public static final DeferredBlock<Block> END_LANTERN =
            registerBlock(
                    "end_lantern",
                    properties -> new EndLanternBlock(
                            properties
                                    .strength(3.5F)
                                    .lightLevel(state -> 15)
                                    .sound(SoundType.LANTERN)
                                    .noOcclusion()
                    )
            );

    public static final DeferredBlock<Block> END_TORCH = BLOCKS.registerBlock(
            "end_torch",
            properties -> new EndTorchBlock(
                    properties
                            .lightLevel(state -> 14)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.WOOD)
            )
    );

    public static final DeferredBlock<Block> END_WALL_TORCH = BLOCKS.registerBlock(
            "end_wall_torch",
            properties -> new EndWallTorchBlock(
                    properties
                            .lightLevel(state -> 14)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.WOOD)
            )
    );

    public static final DeferredBlock<Block> GRASS =
            registerBlock("grass", properties -> new ShortDryGrassBlock(properties.sound(SoundType.GRASS).noCollision()));

    public static final DeferredBlock<Block> END_SPORE =
            registerBlock("end_spore", properties -> new EndSporeBlock(
                    properties.lightLevel(state -> 14).sound(SoundType.GRASS).noCollision()
            ));

    public static final DeferredBlock<Block> CHORUS_ROOTS =
            registerBlock("chorus_roots", properties -> new ChorusRootsBlock(
                    properties.lightLevel(state -> 8).sound(SoundType.GRASS).noCollision()
            ));


    public static final DeferredBlock<Block> CHORUS_SAPLING =
            registerBlock("chorus_sapling", properties ->
                    new SaplingBlock(
                            ModTreeGrowers.CHORUSWOOD,
                            properties
                                    .noCollision()
                                    .randomTicks()
                                    .instabreak()
                                    .sound(SoundType.GRASS)
                    )
            );

    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(
            String name,
            Function<BlockBehaviour.Properties, T> function
    ) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(
            String name,
            DeferredBlock<T> block
    ) {
        EnderriteItems.ITEMS.registerItem(
                name,
                properties -> new BlockItem(
                        block.get(),
                        properties.useBlockDescriptionPrefix()
                )
        );
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
