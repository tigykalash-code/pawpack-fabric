package dev.tigykalash.pawpack.mixin.client;

import dev.tigykalash.pawpack.client.BackpackRenderStateAccess;
import net.minecraft.client.renderer.entity.state.WolfRenderState;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(WolfRenderState.class)
public abstract class WolfRenderStateMixin implements BackpackRenderStateAccess {
    @Unique
    private ItemStack pawpack$backpack = ItemStack.EMPTY;

    @Override
    public ItemStack pawpack$getBackpack() {
        return pawpack$backpack;
    }

    @Override
    public void pawpack$setBackpack(ItemStack backpack) {
        this.pawpack$backpack = backpack == null ? ItemStack.EMPTY : backpack.copy();
    }
}
