package dev.tigykalash.pawpack;

import dev.tigykalash.pawpack.data.BackpackAttachments;
import dev.tigykalash.pawpack.interaction.WolfBackpackInteractions;
import dev.tigykalash.pawpack.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PawPack implements ModInitializer {
    public static final String MOD_ID = "pawpack";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        LOGGER.info("[PawPack] Starting server/common initialization");
        ModItems.register();
        LOGGER.info("[PawPack] Registered backpack item");
        BackpackAttachments.register();
        LOGGER.info("[PawPack] Registered backpack data attachments");
        WolfBackpackInteractions.register();
        LOGGER.info("[PawPack] Registered wolf interactions");
        LOGGER.info("[PawPack] Initialization completed");
    }
}
