# PawPack

Fabric mod for Minecraft 26.3. Adds a dyeable backpack with 27-slot storage to tamed adult wolves.

## Features
- Equip only on tamed adult wolves. Puppies cannot wear backpacks.
- Shift + right-click with an empty hand to open 27-slot storage.
- Uses the Gemini saddlebag layout adapted to PawPack's current renderer: two mirrored side pouches, two cross-body harness bands, leather lids and outer keepers.
- The shape is attached through the existing adult-wolf render layer. No duplicate wolf mixin or second backpack inventory is added.
- Supports exactly the 16 standard Minecraft dye colors through 16 fixed recipes. Re-dyeing replaces the current color; it never mixes or averages.
- Only the visible outer fabric faces are dyeable; inner faces and leather trim, lids, straps and keepers retain their own texture.
- Remove with shears only when all 27 slots are empty.
- Backpack contents and dye color are preserved on removal and on wolf death.

## Gemini code adaptation (0.4.2)
The supplied code was written for Yarn names and an older FeatureRenderer API. PawPack uses Mojang-mapped Minecraft 26.3 and the current SubmitNodeCollector RenderLayer API, so the model cuboids are ported into the existing item-model renderer instead of copied as incompatible classes. The Gemini WolfEntityMixin and 9-slot SimpleInventory are deliberately not installed: PawPack already uses persistent entity attachments and a 27-slot menu. The provided text also had no matching PNG texture or completed ScreenHandler implementation. The model's 8 original cuboids and +90-degree root pitch are converted into item-model coordinates; yaw remains zero as in the provided code.