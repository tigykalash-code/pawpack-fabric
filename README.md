# PawPack

Fabric mod for Minecraft 26.3. Adds a dyeable backpack with 27-slot storage to tamed adult wolves.

## Features
- Equip only on tamed adult wolves. Puppies cannot wear backpacks.
- Shift + right-click with an empty hand to open 27-slot storage.
- Replaced the previous saddlebag model with the newly supplied Blockbench model (model (1).bbmodel).
- Includes both side pouches, their upper flaps and pockets, and the two top harness bands.
- Uses the original 64x64 texture and original UV layout converted to Minecraft item-model UV coordinates.
- Only the two outward-facing side panels of the bag bodies are dyed; straps, flaps, pockets and the remaining texture retain their original appearance.
- Supports exactly the 16 standard Minecraft dye colors through 16 fixed recipes. Re-dyeing replaces the current color; it never mixes or averages.
- Remove with shears only when all 27 slots are empty.
- Backpack contents and dye color are preserved on removal and on wolf death.

## Model conversion (0.4.4)
The supplied model is rotated 90 degrees around the vertical Y axis at render time, after the wolf body pivot correction. Its original geometry and face UV mappings are unchanged.

## Model conversion (0.4.3)
The Blockbench root pivot [0, 10, 2.5] is aligned to the item-model centre [8, 8, 8] and the model's +90-degree pitch is baked into its coordinates for the existing wolf upper-body renderer. All 8 original cuboids and face UVs are retained. UV values are scaled from the Blockbench 32-unit UV space into Minecraft's 16-unit model UV space for the embedded 64x64 PNG. The dyeable UV tile is converted to neutral grayscale with subtle brightness variation so the selected standard dye color is visible without mixing with the original brown texture tint.