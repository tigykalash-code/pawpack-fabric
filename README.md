# PawPack

A Fabric mod for Minecraft 26.3 that adds a wearable, dyeable pair of side saddlebags with 27-slot storage to tamed adult wolves.

## Features

- Equip a backpack on a tamed adult wolf you own. Puppies cannot wear backpacks.
- The backpack opens as a 27-slot inventory with Shift + right-click using an empty hand.
- The old chest display is replaced with two small pouch-shaped saddle bags, one on each flank, joined by a leather strap across the back.
- The complete harness follows the wolf's animated upper body as one model.
- All 16 standard Minecraft dye colors have their own pixel-art pouch texture in the saddlebag texture atlas.
- Dye the backpack with any of the 16 standard Minecraft dyes.
- Remove the backpack with shears only after all 27 slots are empty. The warning is: "Сначала освободите рюкзак собаки".
- The backpack's color is preserved when equipping it, removing it, or dropping it when the wolf dies.
- Empty-hand right-click without Shift is left to vanilla wolf sit/stand behaviour.

## Build

Requires Java 25 and Gradle 9.9. In the repository root, run:

```sh
gradle --no-daemon clean build
```

The JAR is generated in `build/libs/`. GitHub Actions builds it on pushes to `main`, pull requests and manual dispatch; download the JAR from the run's **Artifacts** section.

## Version 0.3.0

Replaces the chest-shaped side packs with a unified saddlebag harness based on a two-pouch reference design. Adds a 4×4 pixel-art texture atlas with 16 dye-specific pouch textures and selects the matching model using the vanilla `minecraft:dyed_color` component.
