package dev.tigykalash.pawpack.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix4f;
import dev.tigykalash.pawpack.client.BackpackRenderStateAccess;
import dev.tigykalash.pawpack.mixin.client.AdultWolfModelAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.animal.wolf.AdultWolfModel;
import net.minecraft.client.model.animal.wolf.WolfModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/** Renders the Blockbench saddlebag model using the wolf upper-body pivot. */
public final class WolfBackpackFeatureRenderer extends RenderLayer<WolfRenderState, WolfModel> {
    private final ItemModelResolver itemModelResolver;

    public WolfBackpackFeatureRenderer(RenderLayerParent<WolfRenderState, WolfModel> parent, ItemModelResolver itemModelResolver) {
        super(parent);
        this.itemModelResolver = itemModelResolver;
    }

    @Override
    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords,
                       WolfRenderState state, float yRot, float xRot) {
        ItemStack backpack = ((BackpackRenderStateAccess) state).pawpack$getBackpack();
        if (backpack == null || backpack.isEmpty() || !(getParentModel() instanceof AdultWolfModel adultWolfModel)) {
            return;
        }

        ItemStackRenderState harnessState = new ItemStackRenderState();
        itemModelResolver.appendItemLayers(harnessState, backpack, ItemDisplayContext.NONE,
                Minecraft.getInstance().level, null, 0);

        poseStack.pushPose();
        // Blockbench pivot [0, 11, 2] maps to item-model centre [8, 8, 8].
        // This preserves the lateral X axis and front/back Z axis of the wolf.
        ((AdultWolfModelAccessor) (Object) adultWolfModel).pawpack$getUpperBody().translateAndRotate(poseStack);
        // Cancel the wolf body pivot's 90-degree X rotation so the bags stay upright.
        poseStack.mulPose(new Matrix4f().rotationX((float) (-Math.PI / 2.0)));
        // Move the harness a little farther to the wolf's right before rotating it.
        poseStack.translate(0.075D, 0.0D, 0.0D);
        // Rotate the complete saddlebag model by 90 degrees around the vertical axis.
        poseStack.mulPose(new Matrix4f().rotationY((float) (Math.PI / 2.0)));
        harnessState.submit(poseStack, submitNodeCollector, lightCoords, 0, 0);
        poseStack.popPose();
    }
}
