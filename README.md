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

## Texture and color fix (0.3.7)
Rebuilt the 64x64 PNG atlas as a valid PNG and checked the PNG stream. The previous 0.3.6 atlas was malformed and could not be fully decoded. UVs now point to distinct tiles for canvas, leather, flap, strap, clasp and bedroll. Only the two outward-facing canvas panels carry tint index 0. The neutral canvas base and less red-biased default dye value prevent the natural backpack from becoming reddish. Explicitly dyed red packs remain red by design.
