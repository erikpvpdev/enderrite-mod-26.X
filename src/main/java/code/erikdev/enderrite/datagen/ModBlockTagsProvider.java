package code.erikdev.enderrite.datagen;

import code.erikdev.enderrite.EnderriteMod;
import code.erikdev.enderrite.block.EnderriteBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, EnderriteMod.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.DIRT)
                .add(
                        EnderriteBlocks.getRK(EnderriteBlocks.END_GRASS.get()),
                        EnderriteBlocks.getRK(EnderriteBlocks.END_SOIL.get()),
                        EnderriteBlocks.getRK(EnderriteBlocks.END_SLUDGE.get()),
                        EnderriteBlocks.getRK(Blocks.END_STONE)
                );

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(EnderriteBlocks.getRK(EnderriteBlocks.ENDERRITE_BLOCK.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.RAW_ENDERRITE_BLOCK.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.ENDERRITE_ORE.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.CRACKED_END_STONE_BRICKS.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.END_STONE_PILLARS.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.END_GRASS.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.END_SLUDGE_BRICKS.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.PACKED_END_SLUDGE.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.END_SLUDGE_BRICK_STAIRS.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.END_SLUDGE_BRICK_SLAB.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.END_SLUDGE_BRICK_WALL.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.CHISELED_END_STONE_BRICKS.get()));

        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(EnderriteBlocks.getRK(EnderriteBlocks.END_SLUDGE.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.END_SOIL.get()));

        tag(BlockTags.SOUL_FIRE_BASE_BLOCKS)
                .add(EnderriteBlocks.getRK(EnderriteBlocks.END_SOIL.get()));


        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(EnderriteBlocks.getRK(EnderriteBlocks.ENDERRITE_ORE.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.LIBRARIAN_TOME.get()));

        tag(BlockTags.LEAVES)
                .add(EnderriteBlocks.CHORUS_LEAVES.key());
        tag(BlockTags.PLANKS)
                .add(EnderriteBlocks.CHORUS_PLANKS.key());
        tag(BlockItemTags.LOGS_THAT_BURN.block())
                .add(EnderriteBlocks.CHORUS_LOG.key())
                .add(EnderriteBlocks.CHORUS_WOOD.key())
                .add(EnderriteBlocks.STRIPPED_CHORUS_LOG.key())
                .add(EnderriteBlocks.STRIPPED_CHORUS_WOOD.key());
        tag(BlockTags.STAIRS)
                .add(EnderriteBlocks.getRK(EnderriteBlocks.CHORUS_STAIRS.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.END_SLUDGE_BRICK_STAIRS.get()));
        tag(BlockTags.SLABS)
                .add(EnderriteBlocks.getRK(EnderriteBlocks.CHORUS_SLAB.get()))
                .add(EnderriteBlocks.getRK(EnderriteBlocks.END_SLUDGE_BRICK_SLAB.get()));
        tag(BlockTags.WALLS)
                .add(EnderriteBlocks.getRK(EnderriteBlocks.END_SLUDGE_BRICK_WALL.get()));
        tag(BlockTags.PRESSURE_PLATES)
                .add(EnderriteBlocks.getRK(EnderriteBlocks.CHORUS_PRESSURE_PLATE.get()));
        tag(BlockTags.BUTTONS)
                .add(EnderriteBlocks.getRK(EnderriteBlocks.CHORUS_BUTTON.get()));

        tag(BlockTags.FENCES).add(EnderriteBlocks.getRK(EnderriteBlocks.CHORUS_FENCE.get()));
        tag(BlockTags.FENCE_GATES).add(EnderriteBlocks.getRK(EnderriteBlocks.CHORUS_FENCE_GATE.get()));

        tag(BlockTags.DOORS).add(EnderriteBlocks.getRK(EnderriteBlocks.CHORUS_DOOR.get()));
        tag(BlockTags.TRAPDOORS).add(EnderriteBlocks.getRK(EnderriteBlocks.CHORUS_TRAPDOOR.get()));
    }
}
