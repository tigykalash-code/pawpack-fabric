package dev.tigykalash.pawpack.inventory;

import dev.tigykalash.pawpack.data.BackpackAttachments;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public final class WolfBackpackContainer extends SimpleContainer {
    private final Wolf wolf;
    private final UUID ownerId;
    private boolean loading;

    public WolfBackpackContainer(Wolf wolf, UUID ownerId) {
        super(BackpackAttachments.SLOT_COUNT);
        this.wolf = wolf;
        this.ownerId = ownerId;

        loading = true;
        List<ItemStack> stored = wolf.getAttachedOrCreate(BackpackAttachments.CONTENTS);
        for (int slot = 0; slot < BackpackAttachments.SLOT_COUNT; slot++) {
            ItemStack stack = slot < stored.size() ? stored.get(slot) : ItemStack.EMPTY;
            super.setItem(slot, stack.copy());
        }
        loading = false;
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (loading || wolf.level().isClientSide() || !wolf.isAlive()) {
            return;
        }

        List<ItemStack> snapshot = new ArrayList<>(BackpackAttachments.SLOT_COUNT);
        for (int slot = 0; slot < BackpackAttachments.SLOT_COUNT; slot++) {
            snapshot.add(super.getItem(slot).copy());
        }
        wolf.setAttached(BackpackAttachments.CONTENTS, snapshot);
    }

    @Override
    public boolean stillValid(Player player) {
        return wolf.isAlive()
                && wolf.getAttachedOrElse(BackpackAttachments.EQUIPPED, false)
                && player.getUUID().equals(ownerId)
                && wolf.isOwnedBy(player)
                && player.distanceToSqr(wolf) < 64.0D;
    }
}
