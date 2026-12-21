package dev.tigykalash.pawpack.data;

import com.mojang.serialization.Codec;
import dev.tigykalash.pawpack.PawPack;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public final class BackpackAttachments {
    public static final int SLOT_COUNT = 27;

    public static final AttachmentType<Boolean> EQUIPPED = AttachmentRegistry.create(
            PawPack.id("backpack_equipped"),
            builder -> builder.initializer(() -> false)
                    .persistent(Codec.BOOL)
                    .syncWith(ByteBufCodecs.BOOL, (player, target) -> true)
    );

    public static final AttachmentType<ItemStack> BACKPACK_STACK = AttachmentRegistry.create(
            PawPack.id("backpack_stack"),
            builder -> builder.initializer(() -> ItemStack.EMPTY)
                    .persistent(ItemStack.OPTIONAL_CODEC)
                    .syncWith(ItemStack.OPTIONAL_STREAM_CODEC, (player, target) -> true)
    );

    public static final AttachmentType<List<ItemStack>> CONTENTS = AttachmentRegistry.create(
            PawPack.id("backpack_contents"),
            builder -> builder.initializer(BackpackAttachments::emptyContents)
                    .persistent(ItemStack.OPTIONAL_CODEC.listOf())
    );

    private BackpackAttachments() {}

    public static List<ItemStack> emptyContents() {
        List<ItemStack> contents = new ArrayList<>(SLOT_COUNT);
        for (int i = 0; i < SLOT_COUNT; i++) {
            contents.add(ItemStack.EMPTY);
        }
        return contents;
    }

    public static void register() {
        PawPack.LOGGER.debug("Registered backpack data attachments");
    }
}
