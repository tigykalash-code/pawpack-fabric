package dev.tigykalash.pawpack.mixin.client;

import dev.tigykalash.pawpack.client.BackpackRenderStateAccess;
import dev.tigykalash.pawpack.data.BackpackAttachments;
import dev.tigykalash.pawpack.item.ModItems;
import net.minecraft.client.renderer.entity.WolfRenderer;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.item.ItemStack;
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
        ItemStack backpack = wolf.getAttachedOrElse(
                BackpackAttachments.BACKPACK_STACK,
                ItemStack.EMPTY
        );
        if (backpack.isEmpty()
                && wolf.getAttachedOrElse(BackpackAttachments.EQUIPPED, false)) {
            // Keep older worlds working when the backpack-stack attachment is absent.
            backpack = new ItemStack(ModItems.BACKPACK);
        }
        ((BackpackRenderStateAccess) state).pawpack$setBackpack(backpack);
    }
}
