# PawPack

Fabric mod for Minecraft 26.3. Adds a dyeable backpack with 27-slot storage to tamed adult wolves.

## Features
- Equip only on tamed adult wolves. Puppies cannot wear backpacks.
- Shift + right-click with an empty hand to open 27-slot storage.
- Two custom side pouches with leather flaps, gold clasps, back straps and a top bedroll.
- Supports all 16 standard Minecraft dye colors.
- Only the two outward-facing fabric panels are dyeable. Leather, straps, buckles and bedroll are not tinted.
- Remove with shears only when all 27 slots are empty.
- Backpack contents and dye color are preserved on removal and on wolf death.

## Texture and tint fix (0.3.8)
Replaced the malformed 0.3.6/0.3.7 PNG with a newly generated 64x64 pixel-art atlas. UVs reference separate tiles for canvas, leather, flap, strap, buckle and bedroll. Only the two outward-facing canvas panels carry tint index 0. The natural default tint is muted sand (#A69A82), avoiding a red-biased natural fabric color. An explicitly red-dyed backpack remains red as expected.
