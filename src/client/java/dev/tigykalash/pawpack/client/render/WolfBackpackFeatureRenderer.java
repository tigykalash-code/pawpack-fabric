package dev.tigykalash.pawpack.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.tigykalash.pawpack.client.BackpackRenderStateAccess;
import dev.tigykalash.pawpack.item.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.animal.wolf.WolfModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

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
        if (!((BackpackRenderStateAccess) state).pawpack$hasBackpack()) {
            return;
        }

        ItemStackRenderState backpackState = new ItemStackRenderState();
        itemModelResolver.appendItemLayers(
                backpackState,
                new ItemStack(ModItems.BACKPACK),
                ItemDisplayContext.GROUND,
                Minecraft.getInstance().level,
                null,
                0
        );

        poseStack.pushPose();
        poseStack.translate(0.0D, 0.43D, 0.0D);
        poseStack.scale(0.58F, 0.58F, 0.58F);
        backpackState.submit(poseStack, submitNodeCollector, lightCoords, 0, 0);
        poseStack.popPose();
    }
}
