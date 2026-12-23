package dev.tigykalash.pawpack.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.tigykalash.pawpack.client.BackpackRenderStateAccess;
import dev.tigykalash.pawpack.client.model.DogSaddlebagsModel;
import dev.tigykalash.pawpack.mixin.client.AdultWolfModelAccessor;
import dev.tigykalash.pawpack.PawPack;
import net.minecraft.client.model.animal.wolf.AdultWolfModel;
import net.minecraft.client.model.animal.wolf.WolfModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.resources.Identifier;

/**
 * Renders PawPack's independently animated ModelPart saddlebags.
 * The fabric parts receive the exact dyed RGB value; straps and leather
 * details are submitted untinted.
 */
public final class WolfBackpackFeatureRenderer extends RenderLayer<WolfRenderState, WolfModel> {
    private static final Identifier TEXTURE =
            PawPack.id("textures/entity/wolf/dog_saddlebags.png");
    private static final RenderType RENDER_TYPE = RenderTypes.entityCutout(TEXTURE);
    private static final int DEFAULT_BAG_COLOR = 0x835432;

    private final DogSaddlebagsModel model;

    public WolfBackpackFeatureRenderer(
            RenderLayerParent<WolfRenderState, WolfModel> parent,
            DogSaddlebagsModel model
    ) {
        super(parent);
        this.model = model;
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
                || !(getParentModel() instanceof AdultWolfModel)) {
            return;
        }

        this.model.setupAnim(state);
        int rgb = DyedItemColor.getOrDefault(backpack, DEFAULT_BAG_COLOR);
        int dyedArgb = 0xFF000000 | (rgb & 0x00FFFFFF);

        poseStack.pushPose();
        // The ModelPart root owns the Gemini pivot and horizontal X pitch.
        // There is deliberately no additional Y-axis rotation here.
        this.model.root.translateAndRotate(poseStack);

        // Leather/harness parts retain the source texture colors.
        submitNodeCollector.submitModelPart(
                this.model.harness, poseStack, RENDER_TYPE,
                lightCoords, OverlayTexture.NO_OVERLAY, null, -1
        );
        submitNodeCollector.submitModelPart(
                this.model.leftBagDetails, poseStack, RENDER_TYPE,
                lightCoords, OverlayTexture.NO_OVERLAY, null, -1
        );
        submitNodeCollector.submitModelPart(
                this.model.rightBagDetails, poseStack, RENDER_TYPE,
                lightCoords, OverlayTexture.NO_OVERLAY, null, -1
        );

        // Only the two canvas pouch bodies receive the selected dye color.
        submitNodeCollector.submitModelPart(
                this.model.leftBagFabric, poseStack, RENDER_TYPE,
                lightCoords, OverlayTexture.NO_OVERLAY, null, dyedArgb
        );
        submitNodeCollector.submitModelPart(
                this.model.rightBagFabric, poseStack, RENDER_TYPE,
                lightCoords, OverlayTexture.NO_OVERLAY, null, dyedArgb
        );

        poseStack.popPose();
    }
}
