package dev.tigykalash.pawpack.client;

import dev.tigykalash.pawpack.client.model.DogSaddlebagsModel;
import dev.tigykalash.pawpack.client.render.WolfBackpackFeatureRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.entity.WolfRenderer;
import net.minecraft.world.entity.EntityTypes;

public final class PawPackClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(
                DogSaddlebagsModel.LAYER_LOCATION,
                DogSaddlebagsModel::createBodyLayer
        );

        LivingEntityRenderLayerRegistrationCallback.EVENT.register(
                (entityType, entityRenderer, registrationHelper, context) -> {
                    if (entityType == EntityTypes.WOLF && entityRenderer instanceof WolfRenderer wolfRenderer) {
                        DogSaddlebagsModel bagsModel = new DogSaddlebagsModel(
                                context.bakeLayer(DogSaddlebagsModel.LAYER_LOCATION)
                        );
                        registrationHelper.register(new WolfBackpackFeatureRenderer(
                                wolfRenderer,
                                bagsModel
                        ));
                    }
                }
        );
    }
}
