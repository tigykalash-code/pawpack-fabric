# PawPack

Fabric mod for Minecraft 26.3. Adds a dyeable backpack with 27-slot storage to tamed adult wolves.

## Features
- Equip only on tamed adult wolves. Puppies cannot wear backpacks.
- Shift + right-click with an empty hand to open 27-slot storage.
- Wolf model uses dedicated ModelPart components based on the latest supplied Gemini bag layout.
- The pouches now sit horizontally along the wolf's flank. The old 90-degree X pitch is removed; there is no added Y-axis rotation.
- The held/inventory item has a separate 3D paired-saddlebags model and a dedicated 32x32 icon atlas. The pouch bodies are dyeable; flaps, straps and clasps are not.
- Supports exactly the 16 standard Minecraft dye colors using fixed RGB recipes. Re-dyeing replaces the current color; colors are never mixed.
- Remove with shears only when all 27 slots are empty.
- Backpack contents and dye color are preserved on removal and on wolf death.

## Rendering and item display (0.4.7)
The mounted model's X pitch is now zero, restoring the long Z dimension of each pouch to the horizontal body axis. The item in hand/inventory no longer reuses the entity's Blockbench atlas; it uses a separate compact 3D item model with an independent pixel-art texture and fixed fabric tint index.
