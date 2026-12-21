package dev.tigykalash.pawpack.client;

import dev.tigykalash.pawpack.client.render.WolfBackpackFeatureRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.renderer.entity.WolfRenderer;
import net.minecraft.world.entity.EntityTypes;

public final class PawPackClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register(
                (entityType, entityRenderer, registrationHelper, context) -> {
                    if (entityType == EntityTypes.WOLF && entityRenderer instanceof WolfRenderer wolfRenderer) {
                        registrationHelper.register(new WolfBackpackFeatureRenderer(
                                wolfRenderer,
                                context.getItemModelResolver()
                        ));
                    }
                }
        );
    }
}
