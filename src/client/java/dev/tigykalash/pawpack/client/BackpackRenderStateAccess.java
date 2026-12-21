package dev.tigykalash.pawpack.client;

import net.minecraft.world.item.ItemStack;

public interface BackpackRenderStateAccess {
    ItemStack pawpack$getBackpack();
    void pawpack$setBackpack(ItemStack backpack);
}
