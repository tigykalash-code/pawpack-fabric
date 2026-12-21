package dev.tigykalash.pawpack.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.tigykalash.pawpack.client.BackpackRenderStateAccess;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import net.minecraft.client.model.animal.wolf.WolfModel;

public final class WolfBackpackFeatureRenderer extends RenderLayer<WolfRenderState, WolfModel> {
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

        // Two miniature chest packs, mounted symmetrically on the wolf's flanks.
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
                ItemDisplayContext.GROUND,
                Minecraft.getInstance().level,
                null,
                0
        );

        poseStack.pushPose();
        poseStack.translate(side * 0.245D, 0.405D, 0.015D);
        poseStack.mulPose(new Matrix4f().rotationY(side > 0.0F ? (float) (Math.PI / 2.0) : (float) (-Math.PI / 2.0)));
        poseStack.scale(0.48F, 0.48F, 0.48F);
        packState.submit(poseStack, submitNodeCollector, lightCoords, 0, 0);
        poseStack.popPose();
    }
}
