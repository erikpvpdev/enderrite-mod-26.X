package code.erikdev.enderrite.worldgen.tree;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

import java.util.List;
import java.util.function.BiConsumer;

public class SpiralTrunkPlacer extends TrunkPlacer {

    public static final MapCodec<SpiralTrunkPlacer> CODEC =
            RecordCodecBuilder.mapCodec(instance ->
                    trunkPlacerParts(instance).apply(instance, SpiralTrunkPlacer::new)
            );

    private static final Direction[] DIRECTIONS = {
            Direction.NORTH,
            Direction.EAST,
            Direction.SOUTH,
            Direction.WEST
    };

    public SpiralTrunkPlacer(int baseHeight, int heightRandA, int heightRandB) {
        super(baseHeight, heightRandA, heightRandB);
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return ModTrunkPlacerTypes.SPIRAL_TRUNK_PLACER.get();
    }

    @Override
    public List<FoliagePlacer.FoliageAttachment> placeTrunk(
            WorldGenLevel level,
            BiConsumer<BlockPos, BlockState> trunkSetter,
            RandomSource random,
            int treeHeight,
            BlockPos origin,
            TreeFeature tree
    ) {

        placeBelowTrunkBlock(level, trunkSetter, random, origin.below(), tree);

        BlockPos lastLog = origin.below();

        int bends = 0;
        int lastBendY = -10;

        for (int y = 0; y < treeHeight; y++) {

            if (y >= treeHeight / 2
                    && y < treeHeight - 3
                    && bends < 2
                    && y - lastBendY >= 4
                    && random.nextFloat() < 0.25F) {

                Direction direction =
                        DIRECTIONS[random.nextInt(DIRECTIONS.length)];

                BlockPos sidePos = lastLog.relative(direction);

                boolean placed = placeLog(
                        level,
                        trunkSetter,
                        random,
                        sidePos,
                        tree,
                        state -> state.hasProperty(RotatedPillarBlock.AXIS)
                                ? state.setValue(
                                RotatedPillarBlock.AXIS,
                                direction.getAxis()
                        )
                                : state
                );

                if (placed) {
                    lastLog = sidePos;
                    bends++;
                    lastBendY = y;
                }
            }

            BlockPos nextPos = lastLog.above();

            if (!placeLog(level, trunkSetter, random, nextPos, tree)) {
                break;
            }

            lastLog = nextPos;
        }

        return List.of(
                new FoliagePlacer.FoliageAttachment(lastLog, 0, false)
        );
    }
}