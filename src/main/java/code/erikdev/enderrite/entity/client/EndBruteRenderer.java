package code.erikdev.enderrite.entity.client;

import code.erikdev.enderrite.EnderriteMod;
import code.erikdev.enderrite.entity.custom.EndBruteEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class EndBruteRenderer extends MobRenderer<EndBruteEntity, EndBruteRenderState, EndBruteModel> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            EnderriteMod.MOD_ID, "textures/entity/end_brute/end_brute.png"
    );

    public EndBruteRenderer(EntityRendererProvider.Context context) {
        super(context, new EndBruteModel(context.bakeLayer(ModModelLayerLocations.END_BRUTE)), 0.5F);
    }

    @Override
    public EndBruteRenderState createRenderState() {
        return new EndBruteRenderState();
    }

    @Override
    public Identifier getTextureLocation(EndBruteRenderState state) {
        return TEXTURE;
    }

    @Override
    public void extractRenderState(EndBruteEntity entity, EndBruteRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.walkAnimationState.copyFrom(entity.walkAnimationState);
        state.attackAnimationState.copyFrom(entity.attackAnimationState);
    }
}
