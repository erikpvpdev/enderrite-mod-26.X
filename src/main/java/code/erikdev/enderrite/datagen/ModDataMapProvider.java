package code.erikdev.enderrite.datagen;

import code.erikdev.enderrite.block.EnderriteBlocks;
import com.jcraft.jorbis.Block;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.BlockTransformAppender;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    public ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
    //    builder(NeoForgeDataMaps.BLOCK_TRANSFORM_APPENDERS)
    //                   .add(EnderriteBlocks.CHORUS_LOG, new BlockTransformAppender(List<>EnderriteBlocks.CHORUS_LOG.get()))
    //                    .add(EnderriteBlocks.CHORUS_WOOD, new BlockTransformAppender(EnderriteBlocks.STRIPPED_CHORUS_WOOD.get()), false);
    }
}