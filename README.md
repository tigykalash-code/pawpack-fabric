# PawPack

A Fabric mod for Minecraft 26.3 that adds a wearable, dyeable custom saddlebag harness with 27-slot storage to tamed adult wolves.

## Features

- Equip a backpack on a tamed adult wolf you own. Puppies cannot wear backpacks.
- The backpack opens as a 27-slot inventory with Shift + right-click using an empty hand.
- Uses the supplied Blockbench model: twin side pouches, harness straps, top bedroll, bone holder and buckles.
- The model follows the wolf's animated upper body.
- Only the two main pouch fabric surfaces are dyeable. Straps, buckles, flaps and decorative pieces keep their original texture colors.
- The neutral fabric texture prevents the default brown tint from turning the pouches red; all 16 standard Minecraft dyes remain supported.
- Remove the backpack with shears only after all 27 slots are empty. The warning is: "Сначала освободите рюкзак собаки".
- The backpack's color is preserved when equipping it, removing it, or dropping it when the wolf dies.
- Empty-hand right-click without Shift is left to vanilla wolf sit/stand behaviour.

## Model conversion

The supplied `wolf_saddlebags_v2.bbmodel` was converted from all 40 original cuboids with their face UVs preserved. Its Blockbench root pivot `[0, 11, 2]` is aligned to the item-model centre `[8, 8, 8]`. The pouch sides therefore align with the wolf's lateral axis and the front/back strap with its body length.

## Build

Requires Java 25 and Gradle 9.9. In the repository root, run:

```sh
gradle --no-daemon clean build
```

The JAR is generated in `build/libs/`. GitHub Actions builds it on pushes to `main`, pull requests and manual dispatch; download the JAR from the run's **Artifacts** section.

## Version 0.3.3

Corrects the Blockbench coordinate and pivot conversion, preserves all original 40 cuboids and UVs, and neutralizes the dyeable pouch fabric so the default brown dye tint renders as brown rather than red.
