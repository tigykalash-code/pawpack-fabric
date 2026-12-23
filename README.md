# PawPack

Fabric mod for Minecraft 26.3. Adds a dyeable backpack with 27-slot storage to tamed adult wolves.

## Features
- Wolf-mounted side bags retain the existing ModelPart display.
- Inventory and held-item model now uses the newly supplied `model (1)(1).bbmodel` and `texture.webp`.
- The inventory item uses the submitted single-bag geometry: body, top flap and outer pocket.
- The new texture is converted from WebP to PNG for Minecraft. The bag body UV islands are neutral grayscale so the selected dye color is not mixed with the source brown; flap and pocket retain their original brown/gold appearance.
- The item has a dedicated GUI/hand display rotation and scale. These changes affect only the item in inventory/hand, not the model attached to the wolf.
- Supports exactly the 16 standard Minecraft dye colors using fixed RGB recipes. Re-dyeing replaces the current color; colors are never mixed.
- Remove with shears only when all 27 slots are empty.
- Backpack contents and dye color are preserved on removal and on wolf death.

## Inventory model update (0.4.10)
Replaced only `assets/pawpack/models/item/backpack.json` and its item icon texture using the newly uploaded Blockbench model and WebP texture. The 3 Blockbench cuboids and all six source UV mappings on each cuboid are preserved. UV coordinates are scaled from Blockbench's 32x32 UV space to Minecraft's 16x16 model UV space. The texture's body UV islands are grayscale; only those six faces receive tint index 0. The flap and pocket remain naturally brown with their gold hardware.


Release 0.4.10 verifies the uploaded 64x64 icon texture byte-for-byte against the generated PNG and keeps the three-cube inventory model from the supplied Blockbench file.
