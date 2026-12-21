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
import org.joml.Matrix4f;

public final class WolfBackpackFeatureRenderer extends RenderLayer<WolfRenderState, WolfModel> {
    private static final float SIDE_OFFSET = 0.31F;
    private static final float PACK_SCALE = 0.36F;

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

        // Render one miniature chest on each side of the wolf.
        renderSidePack(poseStack, submitNodeCollector, lightCoords, backpack, -1.0F);
        renderSidePack(poseStack, submitNodeCollector, lightCoords, backpack, 1.0F);
    }

    private void renderSidePack(
            PoseStack poseStack,
            SubmitNodeCollector submitNodeCollector,
            int lightCoords,
            ItemStack backpack,
            float side
    ) {
        ItemStackRenderState packState = new ItemStackRenderState();
        itemModelResolver.appendItemLayers(
                packState,
                backpack,
                ItemDisplayContext.FIXED,
                Minecraft.getInstance().level,
                null,
                0
        );

        poseStack.pushPose();

        if (getParentModel() instanceof AdultWolfModel adultWolfModel) {
            // Follow the animated upper body so the chests stay attached while the wolf sits or moves.
            ModelPart upperBody = ((AdultWolfModelAccessor) (Object) adultWolfModel).pawpack$getUpperBody();
            // Use the upper-body pivot and yaw, but intentionally ignore pitch and roll.
            // This keeps each chest upright even while the wolf sits or bends.
            poseStack.translate(upperBody.x / 16.0F, upperBody.y / 16.0F, upperBody.z / 16.0F);
            if (upperBody.yRot != 0.0F) {
                poseStack.mulPose(new Matrix4f().rotationY(upperBody.yRot));
            }
            poseStack.translate(side * SIDE_OFFSET, -0.08D, 0.04D);
        } else {
            // Safe fallback for baby wolf models.
            poseStack.translate(side * SIDE_OFFSET, 0.04D, 0.04D);
        }

        // Turn the latch toward the outside of each flank.
        float rotation = side > 0.0F ? (float) (-Math.PI / 2.0) : (float) (Math.PI / 2.0);
        poseStack.mulPose(new Matrix4f().rotationY(rotation));
        poseStack.scale(PACK_SCALE, PACK_SCALE, PACK_SCALE);
        packState.submit(poseStack, submitNodeCollector, lightCoords, 0, 0);
        poseStack.popPose();
    }
}
