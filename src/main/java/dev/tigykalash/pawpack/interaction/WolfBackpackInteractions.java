package dev.tigykalash.pawpack.interaction;

import dev.tigykalash.pawpack.data.BackpackAttachments;
import dev.tigykalash.pawpack.inventory.WolfBackpackContainer;
import dev.tigykalash.pawpack.item.ModItems;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

import java.util.List;

public final class WolfBackpackInteractions {
    private WolfBackpackInteractions() {}

    public static void register() {
        UseEntityCallback.EVENT.register(WolfBackpackInteractions::onUseEntity);
        ServerLivingEntityEvents.AFTER_DEATH.register(WolfBackpackInteractions::onEntityDeath);
    }

    private static InteractionResult onUseEntity(
            Player player,
            Level level,
            InteractionHand hand,
            Entity entity,
            EntityHitResult hitResult
    ) {
        if (!(entity instanceof Wolf wolf) || player.isSpectator()) {
            return InteractionResult.PASS;
        }

        ItemStack held = player.getItemInHand(hand);
        boolean equipped = wolf.getAttachedOrElse(BackpackAttachments.EQUIPPED, false);

        // Equip either the plain backpack or a dyed one.
        if (held.is(ModItems.BACKPACK)) {
            if (wolf.isBaby()) {
                if (!level.isClientSide()) {
                    message(player, "message.pawpack.baby");
                }
                return InteractionResult.SUCCESS;
            }
            if (!wolf.isTame()) {
                return InteractionResult.PASS;
            }
            if (level.isClientSide()) {
                return InteractionResult.SUCCESS;
            }
            if (!wolf.isOwnedBy(player)) {
                message(player, "message.pawpack.not_owner");
                return InteractionResult.SUCCESS;
            }
            if (equipped) {
                message(player, "message.pawpack.already_equipped");
                return InteractionResult.SUCCESS;
            }

            ItemStack equippedBackpack = held.copy();
            equippedBackpack.setCount(1);
            wolf.setAttached(BackpackAttachments.EQUIPPED, true);
            wolf.setAttached(BackpackAttachments.BACKPACK_STACK, equippedBackpack);
            wolf.setAttached(BackpackAttachments.CONTENTS, BackpackAttachments.emptyContents());
            if (!player.getAbilities().instabuild) {
                held.shrink(1);
            }
            message(player, "message.pawpack.equipped");
            return InteractionResult.SUCCESS;
        }

        // Remove an empty backpack with shears.
        if (held.is(Items.SHEARS) && equipped) {
            if (level.isClientSide()) {
                return InteractionResult.SUCCESS;
            }
            if (!wolf.isOwnedBy(player)) {
                message(player, "message.pawpack.not_owner");
                return InteractionResult.SUCCESS;
            }
            if (!isInventoryEmpty(wolf)) {
                message(player, "message.pawpack.not_empty");
                return InteractionResult.SUCCESS;
            }

            ItemStack backpack = getBackpackStack(wolf);
            wolf.removeAttached(BackpackAttachments.EQUIPPED);
            wolf.removeAttached(BackpackAttachments.BACKPACK_STACK);
            wolf.removeAttached(BackpackAttachments.CONTENTS);
            ServerLevel serverLevel = (ServerLevel) level;
            if (!player.getInventory().add(backpack)) {
                wolf.spawnAtLocation(serverLevel, backpack);
            }
            message(player, "message.pawpack.removed");
            return InteractionResult.SUCCESS;
        }

        // Open with Shift + right click and an empty hand.
        if (held.isEmpty() && player.isShiftKeyDown() && equipped) {
            if (level.isClientSide()) {
                return InteractionResult.SUCCESS;
            }
            if (!wolf.isOwnedBy(player)) {
                message(player, "message.pawpack.not_owner");
                return InteractionResult.SUCCESS;
            }

            player.openMenu(new SimpleMenuProvider(
                    (containerId, inventory, menuPlayer) -> new ChestMenu(
                            MenuType.GENERIC_9x3,
                            containerId,
                            inventory,
                            new WolfBackpackContainer(wolf, menuPlayer.getUUID()),
                            3
                    ),
                    Component.translatable("container.pawpack.backpack")
            ));
            return InteractionResult.SUCCESS;
        }

        // PASS preserves vanilla empty-hand sit/stand interactions.
        return InteractionResult.PASS;
    }

    private static ItemStack getBackpackStack(Wolf wolf) {
        ItemStack stored = wolf.getAttachedOrElse(BackpackAttachments.BACKPACK_STACK, ItemStack.EMPTY);
        if (stored.isEmpty()) {
            // Backwards compatibility for wolves already equipped in version 0.1.2.
            return new ItemStack(ModItems.BACKPACK);
        }
        return stored.copy();
    }

    private static boolean isInventoryEmpty(Wolf wolf) {
        List<ItemStack> contents = wolf.getAttachedOrCreate(BackpackAttachments.CONTENTS);
        for (ItemStack stack : contents) {
            if (!stack.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private static void onEntityDeath(LivingEntity entity, DamageSource damageSource) {
        if (!(entity instanceof Wolf wolf)
                || !(wolf.level() instanceof ServerLevel serverLevel)
                || !wolf.getAttachedOrElse(BackpackAttachments.EQUIPPED, false)) {
            return;
        }

        wolf.spawnAtLocation(serverLevel, getBackpackStack(wolf));
        for (ItemStack stack : wolf.getAttachedOrCreate(BackpackAttachments.CONTENTS)) {
            if (!stack.isEmpty()) {
                wolf.spawnAtLocation(serverLevel, stack.copy());
            }
        }
        wolf.removeAttached(BackpackAttachments.EQUIPPED);
        wolf.removeAttached(BackpackAttachments.BACKPACK_STACK);
        wolf.removeAttached(BackpackAttachments.CONTENTS);
    }

    private static void message(Player player, String translationKey) {
        player.sendOverlayMessage(Component.translatable(translationKey));
    }
}
