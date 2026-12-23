package dev.tigykalash.pawpack.client.model;

import dev.tigykalash.pawpack.PawPack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.WolfRenderState;

/**
 * Separate ModelPart model for the PawPack wolf saddlebags.
 *
 * Geometry and UV layout are adapted from the user's latest Gemini model
 * source. Fabric bodies are separated from leather/harness details so only
 * the fabric receives the backpack's dye color.
 */
public final class DogSaddlebagsModel {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(PawPack.id("dog_saddlebags"), "main");

    public final ModelPart root;
    public final ModelPart harness;
    public final ModelPart leftBagFabric;
    public final ModelPart leftBagDetails;
    public final ModelPart rightBagFabric;
    public final ModelPart rightBagDetails;

    public DogSaddlebagsModel(ModelPart bakedRoot) {
        this.root = bakedRoot.getChild("dog_saddlebags");
        this.harness = this.root.getChild("harness");
        this.leftBagFabric = this.root.getChild("bag_left_fabric");
        this.leftBagDetails = this.root.getChild("bag_left_details");
        this.rightBagFabric = this.root.getChild("bag_right_fabric");
        this.rightBagDetails = this.root.getChild("bag_right_details");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition modelRoot = mesh.getRoot();

        PartDefinition saddlebags = modelRoot.addOrReplaceChild(
                "dog_saddlebags",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, 14.0F, 2.0F)
        );

        // Two straps running across the wolf's back.
        saddlebags.addOrReplaceChild(
                "harness",
                CubeListBuilder.create()
                        .texOffs(18, 20)
                        .addBox(-3.2F, -3.35F, 1.75F, 6.4F, 0.35F, 0.5F)
                        .texOffs(18, 20)
                        .addBox(-3.2F, -3.35F, -2.25F, 6.4F, 0.35F, 0.5F),
                PartPose.ZERO
        );

        // Left pouch: the main canvas body can be dyed independently.
        saddlebags.addOrReplaceChild(
                "bag_left_fabric",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(3.0F, -1.0F, -3.0F, 2.8F, 3.3F, 6.0F),
                PartPose.ZERO
        );

        saddlebags.addOrReplaceChild(
                "bag_left_details",
                CubeListBuilder.create()
                        .texOffs(0, 10)
                        .addBox(2.9F, -3.0F, -3.1F, 3.1F, 2.0F, 6.2F)
                        .texOffs(19, 0)
                        .addBox(5.6F, -0.7F, -1.7F, 0.8F, 2.2F, 3.4F),
                PartPose.ZERO
        );

        // Right pouch mirrors the left pouch.
        saddlebags.addOrReplaceChild(
                "bag_right_fabric",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-5.8F, -1.0F, -3.0F, 2.8F, 3.3F, 6.0F),
                PartPose.ZERO
        );

        saddlebags.addOrReplaceChild(
                "bag_right_details",
                CubeListBuilder.create()
                        .texOffs(0, 10)
                        .addBox(-6.0F, -3.0F, -3.1F, 3.1F, 2.0F, 6.2F)
                        .texOffs(19, 0)
                        .addBox(-6.4F, -0.7F, -1.7F, 0.8F, 2.2F, 3.4F),
                PartPose.ZERO
        );

        return LayerDefinition.create(mesh, 32, 32);
    }

    public void setupAnim(WolfRenderState state) {
        if (state.isSitting) {
            this.root.setPos(0.0F, 18.0F, 0.0F);
            this.root.xRot = 0.0F;
        } else {
            this.root.setPos(0.0F, 14.0F, 2.0F);
            // Keep the long side of each pouch aligned horizontally with the wolf's body.
            this.root.xRot = 0.0F;
        }

        // No vertical-axis rotation: yaw remains zero.
        this.root.yRot = 0.0F;
        this.root.zRot = state.getBodyRollAngle(0.0F);
    }
}
