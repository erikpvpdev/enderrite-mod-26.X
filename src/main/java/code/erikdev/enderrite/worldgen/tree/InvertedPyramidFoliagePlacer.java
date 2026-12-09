package code.erikdev.enderrite.worldgen.tree;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;

public class InvertedPyramidFoliagePlacer extends FoliagePlacer {

    public static final MapCodec<InvertedPyramidFoliagePlacer> CODEC =
            RecordCodecBuilder.mapCodec(instance ->
                    foliagePlacerParts(instance)
                            .and(Codec.intRange(1, 8)
                                    .fieldOf("height")
                                    .forGetter(inst -> inst.height))
                            .apply(instance, InvertedPyramidFoliagePlacer::new)
            );

    private final int height;

    public InvertedPyramidFoliagePlacer(
            net.minecraft.util.valueproviders.IntProvider radius,
            net.minecraft.util.valueproviders.IntProvider offset,
            int height
    ) {
        super(radius, offset);
        this.height = height;
    }

    @Override
    protected FoliagePlacerType<?> type() {
        return ModFoliagePlacerTypes.INVERTED_PYRAMID_FOLIAGE_PLACER.get();
    }

    @Override
    protected void createFoliage(
            WorldGenLevel level,
            FoliageSetter foliageSetter,
            RandomSource random,
            TreeFeature tree,
            int treeHeight,
            FoliageAttachment foliageAttachment,
            int foliageHeight,
            int leafRadius,
            int offset
    ) {

        BlockPos center = foliageAttachment.pos();

        for (int layer = 0; layer < foliageHeight; layer++) {

            int currentRadius = Math.max(
                    0,
                    leafRadius - (layer == foliageHeight - 1 ? 1 : 0)
            );

            BlockPos layerPos = center.above(offset + layer + 1);

            placeLeavesRow(
                    level,
                    foliageSetter,
                    random,
                    tree,
                    layerPos,
                    currentRadius,
                    0,
                    foliageAttachment.doubleTrunk()
            );
        }
    }

    @Override
    public int foliageHeight(RandomSource random, int treeHeight, TreeFeature tree) {
        return height;
    }

    @Override
    protected boolean shouldSkipLocation(
            RandomSource random,
            int dx,
            int y,
            int dz,
            int currentRadius,
            boolean doubleTrunk
    ) {
        return false;
    }
}