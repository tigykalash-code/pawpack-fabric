# PawPack

Fabric mod for Minecraft 26.3. Adds a dyeable backpack with 27-slot storage to tamed adult wolves.

## Features
- Equip only on tamed adult wolves. Puppies cannot wear backpacks.
- Shift + right-click with an empty hand to open the 27-slot inventory.
- Custom PawPack model: two independent side pouches, leather flaps and buckles, top harness straps and a compact bedroll.
- Only the outward-facing fabric panels are dyeable. The dog's fur, inner pouch faces, leather trim and metal details are not tinted.
- Supports all 16 standard Minecraft dye colors.
- Remove with shears only when all 27 slots are empty.
- Backpack contents and dye color are preserved when removed or when the wolf dies.

## Model and tint fix (0.3.6)
Replaces the previous Blockbench conversion with an original symmetric side-pouch model. The previous model marked all six faces of each pouch body as dyeable, which could place tinted faces against the wolf's body. The new model marks only the two outward-facing pouch panels with tint index 0. Its fabric base is neutral white so the Minecraft dye color is applied predictably; leather, straps, buckles and bedroll retain separate natural textures.
