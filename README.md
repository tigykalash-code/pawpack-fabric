# PawPack

Fabric mod for Minecraft 26.3. Adds a dyeable backpack with 27-slot storage to tamed adult wolves.

## Features
- Equip only on tamed adult wolves. Puppies cannot wear backpacks.
- Shift + right-click with an empty hand to open 27-slot storage.
- Uses a dedicated Java ModelPart model based on the user's latest Gemini saddlebag source.
- Left pouch, right pouch, harness straps, and leather details are independent model parts.
- The entity model uses a verified 32×32 pixel-art texture with separate, non-overlapping UV regions for canvas, leather lids, pockets and straps.
- The model pivot is (0, 14, 2), with a 90-degree horizontal X-axis pitch when standing and zero vertical Y-axis yaw. Sitting uses the source model's 45-degree pitch and adjusted pivot.
- Only the two fabric pouch bodies are dyed. Harness, flaps and pockets keep their original texture colors.
- Supports exactly the 16 standard Minecraft dye colors using fixed RGB recipes. Re-dyeing replaces the current color; colors are never averaged.
- Remove with shears only when all 27 slots are empty.
- Backpack contents and dye color are preserved on removal and on wolf death.

## Rendering changes (0.4.6)
The item-JSON entity render has been replaced with a dedicated ModelPart hierarchy. The latest supplied Gemini geometry is preserved as 8 cuboids grouped into harness, left pouch and right pouch sections. The previous vertical Y rotation is removed; the model root uses a horizontal X pitch of 90 degrees while standing. The separate 32×32 entity texture is newly generated and verified as a valid PNG, and its UV regions no longer overlap between canvas, lids, pockets and harness. The existing backpack attachments, 27-slot inventory, interaction logic and 16 exact-color recipes are unchanged.
