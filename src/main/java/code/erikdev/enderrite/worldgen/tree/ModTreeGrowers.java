package code.erikdev.enderrite.worldgen.tree;

import code.erikdev.enderrite.EnderriteMod;
import code.erikdev.enderrite.worldgen.ModFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.grower.TreeGrower;

public class ModTreeGrowers {
    public static final TreeGrower CHORUSWOOD = new TreeGrower(EnderriteMod.MOD_ID + ":choruswood",
            WeightedList.of(ModFeatures.CHORUS_WOOD_KEY), WeightedList.of(), WeightedList.of(), null);
}
