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

/**
 * Renders two miniature chest-shaped panniers on the wolf's flanks.
 *
 * The chests are rendered in NONE context so the item's GUI/fixed display
 * transforms cannot rotate or squash the model a second time. Their world
 * orientation and size are controlled entirely here.
 */
public final class WolfBackpackFeatureRenderer extends RenderLayer<WolfRenderState, WolfModel> {
    // Distance from the wolf's centre to the centre of each side chest.
    private static final float SIDE_OFFSET = 0.37F;
    // The chest model is one block wide; this makes each pannier about 0.20 blocks.
    private static final float PACK_SCALE = 0.205F;
    private static final float PACK_Y_OFFSET = -0.12F;
    private static final float PACK_Z_OFFSET = 0.0F;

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

        // Both sides use the exact same stack, including minecraft:dyed_color.
        renderSideChest(poseStack, submitNodeCollector, lightCoords, backpack, -1.0F);
        renderSideChest(poseStack, submitNodeCollector, lightCoords, backpack, 1.0F);
    }

    private void renderSideChest(
            PoseStack poseStack,
            SubmitNodeCollector submitNodeCollector,
            int lightCoords,
            ItemStack backpack,
            float side
    ) {
        ItemStackRenderState chestState = new ItemStackRenderState();
        itemModelResolver.appendItemLayers(
                chestState,
                backpack,
                // Do not inherit the item's fixed-display rotation/scale.
                ItemDisplayContext.NONE,
                Minecraft.getInstance().level,
                null,
                0
        );

        poseStack.pushPose();

        if (getParentModel() instanceof AdultWolfModel adultWolfModel) {
            ModelPart upperBody = ((AdultWolfModelAccessor) (Object) adultWolfModel).pawpack$getUpperBody();

            // Follow only the body's pivot and heading. Ignoring pitch/roll
            // keeps both chests upright and level when the wolf sits or moves.
            poseStack.translate(
                    upperBody.x / 16.0F,
                    upperBody.y / 16.0F,
                    upperBody.z / 16.0F
            );
            if (upperBody.yRot != 0.0F) {
                poseStack.mulPose(new Matrix4f().rotationY(upperBody.yRot));
            }
        } else {
            // Fallback for a non-adult model; baby wolves cannot be equipped.
            poseStack.translate(0.0D, 0.0D, 0.0D);
        }

        // Position each chest just outside the ribs, centred below the shoulders.
        poseStack.translate(side * SIDE_OFFSET, PACK_Y_OFFSET, PACK_Z_OFFSET);

        // The model's latch is on its front face: rotate it outward on each flank.
        float outwardYaw = side > 0.0F
                ? (float) (-Math.PI / 2.0)
                : (float) (Math.PI / 2.0);
        // User-requested 180-degree turn around the vertical (Y) axis.
        poseStack.mulPose(new Matrix4f().rotationY(outwardYaw + (float) Math.PI));

        poseStack.scale(PACK_SCALE, PACK_SCALE, PACK_SCALE);
        chestState.submit(poseStack, submitNodeCollector, lightCoords, 0, 0);
        poseStack.popPose();
    }
}
