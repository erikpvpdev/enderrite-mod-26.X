package code.erikdev.enderrite.entity.client;

import code.erikdev.enderrite.EnderriteMod;
import code.erikdev.enderrite.entity.custom.EndZombieEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class EndZombieRenderer extends MobRenderer<EndZombieEntity, EndZombieRenderState, EndZombieModel> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            EnderriteMod.MOD_ID, "textures/entity/end_zombie/end_zombie.png"
    );

    public EndZombieRenderer(EntityRendererProvider.Context context) {
        super(context, new EndZombieModel(context.bakeLayer(ModModelLayerLocations.END_ZOMBIE)), 0.5F);
    }

    @Override
    public EndZombieRenderState createRenderState() {
        return new EndZombieRenderState();
    }

    @Override
    public Identifier getTextureLocation(EndZombieRenderState state) {
        return TEXTURE;
    }

    @Override
    public void extractRenderState(EndZombieEntity entity, EndZombieRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.walkAnimationState.copyFrom(entity.walkAnimationState);
        state.attackAnimationState.copyFrom(entity.attackAnimationState);
    }
}
