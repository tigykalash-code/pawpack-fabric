# PawPack

Fabric mod for Minecraft 26.3. Adds a dyeable backpack with 27-slot storage to tamed adult wolves.

## Features
- Equip only on tamed adult wolves. Puppies cannot wear backpacks.
- Shift + right-click with an empty hand to open 27-slot storage.
- Wolf-mounted display remains the twin side-pouch ModelPart design from the supplied model.
- Inventory and held-item display is now a separate minimalist 3D chest-bag: one compact fabric body, a leather lid, a central strap, a small gold clasp and narrow side bindings.
- The item preview uses its own 32x32 pixel-art atlas; it does not change the texture or geometry rendered on the wolf.
- The body uses the same fixed 16-color dye system. The grayscale fabric tile keeps each color clean; leather, strap and clasp are not tinted.
- Exactly 16 fixed dye recipes are retained. Re-dyeing replaces the old color; colors never mix.
- Remove with shears only when all 27 slots are empty.
- Backpack contents and dye color are preserved on removal and on wolf death.

## Item icon update (0.4.8)
Replaced the handheld/inventory double-saddlebag icon with one small chest-shaped pouch. The item model has six cuboids for the body, flap, front strap, buckle and side bindings. Its separate 32x32 texture contains neutral grayscale fabric and untinted leather/gold detail tiles. The wolf-mounted ModelPart renderer and its entity texture are unchanged.
