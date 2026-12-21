# PawPack

A Fabric mod for Minecraft 26.3 that adds a wearable, dyeable backpack with 27-slot storage to tamed adult wolves.

## Features

- Equip a backpack on a tamed adult wolf you own. Puppies cannot wear backpacks.
- The backpack opens as a 27-slot inventory with Shift + right-click using an empty hand.
- Dog-side 3D rendering is temporarily disabled while a custom Blockbench model is being prepared.
- Dye the backpack with any of the 16 standard Minecraft dyes.
- Remove the backpack with shears only after all 27 slots are empty. The warning is: "Сначала освободите рюкзак собаки".
- The backpack's color is preserved when equipping it, removing it, or dropping it when the wolf dies.
- Empty-hand right-click without Shift is left to vanilla wolf sit/stand behaviour.

## Custom 3D model

Create the model in Blockbench and provide:
- the editable `.bbmodel` project;
- PNG texture(s), preferably a 16×16, 32×32 or 64×64 pixel-art texture;
- optionally, screenshots showing the desired placement on the wolf.

The model will be integrated into the client renderer separately from the backpack storage and dye data.

## Build

Requires Java 25 and Gradle 9.9. In the repository root, run:

```sh
gradle --no-daemon clean build
```

The JAR is generated in `build/libs/`. GitHub Actions builds it on pushes to `main`, pull requests and manual dispatch; download the JAR from the run's **Artifacts** section.

## Version 0.3.1

Temporarily disables wolf-side visual rendering and client mixins while preserving the backpack item, dye support, interaction logic and 27-slot inventory.
