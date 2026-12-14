package code.erikdev.enderrite.entity.client;

import code.erikdev.enderrite.EnderriteMod;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public final class ModModelLayerLocations {
    public static final ModelLayerLocation END_ZOMBIE = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, "end_zombie"), "main"
    );
    public static final ModelLayerLocation END_BRUTE = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(EnderriteMod.MOD_ID, "end_brute"), "main"
    );

    private ModModelLayerLocations() {
    }
}
