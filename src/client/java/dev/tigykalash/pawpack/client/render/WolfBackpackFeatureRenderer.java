package dev.tigykalash.pawpack.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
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

/** Renders the supplied Blockbench saddlebag harness on an adult wolf. */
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
        if (backpack == null || backpack.isEmpty()
                || !(getParentModel() instanceof AdultWolfModel adultWolfModel)) {
            return;
        }

        ItemStackRenderState harnessState = new ItemStackRenderState();
        itemModelResolver.appendItemLayers(
                harnessState,
                backpack,
                ItemDisplayContext.NONE,
                Minecraft.getInstance().level,
                null,
                0
        );

        poseStack.pushPose();
        ((AdultWolfModelAccessor) (Object) adultWolfModel)
                .pawpack$getUpperBody()
                .translateAndRotate(poseStack);
        harnessState.submit(poseStack, submitNodeCollector, lightCoords, 0, 0);
        poseStack.popPose();
    }
}
