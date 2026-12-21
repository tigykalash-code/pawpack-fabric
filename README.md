# PawPack

Fabric mod for Minecraft 26.3. Adds a dyeable backpack with 27-slot storage to tamed adult wolves.

## Features
- Equip only on tamed adult wolves. Puppies cannot wear backpacks.
- Shift + right-click with an empty hand to open 27-slot storage.
- Two custom side pouches with leather flaps, gold clasps, back straps and a top bedroll.
- Backpack color is selected from exactly the 16 standard Minecraft dye colors.
- Each dye has its own shapeless crafting recipe. It writes a fixed `minecraft:dyed_color` RGB value; colors never combine or average.
- Re-dyeing a backpack replaces its previous color with the newly selected one.
- Only the two outward-facing fabric panels are dyed. Leather, straps, buckles and bedroll keep their own texture colors.
- The fabric texture is neutral grayscale, so it contributes shading only and does not add a brown or red tint to the selected color.
- Remove with shears only when all 27 slots are empty.
- Backpack contents and dye color are preserved on removal and on wolf death.

## Exact color recipes (0.4.0)
The old `minecraft:crafting_dye` recipe has been removed because it blends input colors. It is replaced by 16 explicit shapeless recipes, each requiring one backpack and exactly one vanilla dye. Each recipe outputs one backpack with that dye's fixed vanilla RGB value in `minecraft:dyed_color`. A later dyeing operation replaces the previous color; it does not mix with it.

The 16 options are white, orange, magenta, light blue, yellow, lime, pink, gray, light gray, cyan, purple, blue, brown, green, red and black.

## Texture
The dyeable fabric UV tile is neutral grayscale. Minecraft's item dye tint multiplies the grayscale fabric, preserving the selected dye hue while keeping the texture's pixel shading. Non-fabric parts do not use a tint index.
