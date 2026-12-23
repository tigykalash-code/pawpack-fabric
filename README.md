# PawPack

Fabric mod for Minecraft 26.3. Adds a dyeable backpack with 27-slot storage to tamed adult wolves.

## Features
- Equip only on tamed adult wolves. Puppies cannot wear backpacks.
- Shift + right-click with an empty hand to open 27-slot storage.
- Uses a dedicated Java ModelPart model based on the user's latest Gemini saddlebag source.
- Left pouch, right pouch, harness straps, and leather details are independent model parts.
- The model uses the supplied 32×32 Gemini texture at `textures/entity/wolf/dog_saddlebags.png`.
- The model pivot is (0, 14, 2), with a 90-degree horizontal X-axis pitch when standing and zero vertical Y-axis yaw. Sitting uses the source model's 45-degree pitch and adjusted pivot.
- Only the two fabric pouch bodies are dyed. Harness, flaps and pockets keep the original texture colors.
- Supports exactly the 16 standard Minecraft dye colors using fixed RGB recipes. Re-dyeing replaces the current color; colors are never averaged.
- Remove with shears only when all 27 slots are empty.
- Backpack contents and dye color are preserved on removal and on wolf death.

## Rendering changes (0.4.5)
Replaces the item-JSON-as-entity-render solution with a dedicated `ModelPart` hierarchy. This allows the harness, left pouch, right pouch, and dyed fabric surfaces to be submitted independently. The previous 90-degree vertical Y rotation has been removed. The 90-degree horizontal X rotation is now part of the model root pose, following the uploaded model source. The existing backpack attachments, 27-slot inventory, interaction logic and 16 exact-color recipes are unchanged.
