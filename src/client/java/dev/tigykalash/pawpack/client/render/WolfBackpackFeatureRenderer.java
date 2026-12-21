package dev.tigykalash.pawpack.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.tigykalash.pawpack.client.BackpackRenderStateAccess;
import dev.tigykalash.pawpack.mixin.client.AdultWolfModelAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.animal.wolf.AdultWolfModel;
import net.minecraft.client.model.animal.wolf.WolfModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/**
 * Draws one unified saddlebag harness: a pouch on each flank, joined by
 * a leather strap across the wolf's back. The model itself contains both bags.
 */
public final class WolfBackpackFeatureRenderer extends RenderLayer<WolfRenderState, WolfModel> {
    private static final float HARNESS_SCALE = 0.72F;

    private final ItemModelResolver itemModelResolver;

    public WolfBackpackFeatureRenderer(
            RenderLayerParent<WolfRenderState, WolfModel> parent,
            ItemModelResolver itemModelResolver
    ) {
        super(parent);
        this.itemModelResolver = itemModelResolver;
    }

    @Override
    public void submit(
            PoseStack poseStack,
            SubmitNodeCollector submitNodeCollector,
            int lightCoords,
            WolfRenderState state,
            float yRot,
            float xRot
    ) {
        ItemStack backpack = ((BackpackRenderStateAccess) state).pawpack$getBackpack();
        if (backpack == null || backpack.isEmpty()) {
            return;
        }

        // New packs cannot be equipped on puppies. Skip their smaller model as well.
        if (!(getParentModel() instanceof AdultWolfModel adultWolfModel)) {
            return;
        }

        ItemStackRenderState harnessState = new ItemStackRenderState();
        itemModelResolver.appendItemLayers(
                harnessState,
                backpack,
                // NONE prevents an item-in-hand/fixed-display transform from rotating the harness.
                ItemDisplayContext.NONE,
                Minecraft.getInstance().level,
                null,
                0
        );

        poseStack.pushPose();

        // Attach the complete saddlebag set to the animated torso.
        // Both side pouches and the connecting strap therefore move as one piece.
        ModelPart upperBody = ((AdultWolfModelAccessor) (Object) adultWolfModel).pawpack$getUpperBody();
        upperBody.translateAndRotate(poseStack);

        poseStack.scale(HARNESS_SCALE, HARNESS_SCALE, HARNESS_SCALE);
        harnessState.submit(poseStack, submitNodeCollector, lightCoords, 0, 0);

        poseStack.popPose();
    }
}
