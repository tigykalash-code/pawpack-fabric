package dev.tigykalash.pawpack.mixin.client;

import dev.tigykalash.pawpack.client.BackpackRenderStateAccess;
import dev.tigykalash.pawpack.data.BackpackAttachments;
import net.minecraft.client.renderer.entity.WolfRenderer;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.world.entity.animal.wolf.Wolf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WolfRenderer.class)
public abstract class WolfRendererMixin {
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void pawpack$copyBackpackState(
            Wolf wolf,
            WolfRenderState state,
            float partialTicks,
            CallbackInfo ci
    ) {
        ((BackpackRenderStateAccess) state).pawpack$setBackpack(
                wolf.getAttachedOrElse(BackpackAttachments.EQUIPPED, false)
        );
    }
}
