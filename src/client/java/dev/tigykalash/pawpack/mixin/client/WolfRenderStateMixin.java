package dev.tigykalash.pawpack.mixin.client;

import dev.tigykalash.pawpack.client.BackpackRenderStateAccess;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(WolfRenderState.class)
public abstract class WolfRenderStateMixin implements BackpackRenderStateAccess {
    @Unique
    private boolean pawpack$hasBackpack;

    @Override
    public boolean pawpack$hasBackpack() {
        return pawpack$hasBackpack;
    }

    @Override
    public void pawpack$setBackpack(boolean hasBackpack) {
        this.pawpack$hasBackpack = hasBackpack;
    }
}
