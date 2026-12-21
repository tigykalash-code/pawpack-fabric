# PawPack

A Fabric mod for Minecraft 26.3 that adds a wearable, dyeable custom saddlebag harness with 27-slot storage to tamed adult wolves.

## Features

- Equip a backpack on a tamed adult wolf you own. Puppies cannot wear backpacks.
- The backpack opens as a 27-slot inventory with Shift + right-click using an empty hand.
- Uses the supplied Blockbench model: twin side pouches, harness straps, top bedroll, bone holder and buckles.
- The model follows the animated upper body of the wolf.
- The main pouch fabric uses the item's `minecraft:dyed_color` component and supports all 16 standard Minecraft dye colors. Straps, buckles and other trim keep their original texture colors.
- Remove the backpack with shears only after all 27 slots are empty. The warning is: "Сначала освободите рюкзак собаки".
- The backpack's color is preserved when equipping it, removing it, or dropping it when the wolf dies.
- Empty-hand right-click without Shift is left to vanilla wolf sit/stand behaviour.

## Custom model

The supplied `wolf_saddlebags_v2.bbmodel` was converted to a Minecraft item model with its embedded 128×128 texture. The model's origin is aligned to the wolf's upper-body pivot. Dye tinting applies only to the two main fabric pouch bodies; leather straps, hardware and decorative elements are not tinted.

## Build

Requires Java 25 and Gradle 9.9. In the repository root, run:

```sh
gradle --no-daemon clean build
```

The JAR is generated in `build/libs/`. GitHub Actions builds it on pushes to `main`, pull requests and manual dispatch; download the JAR from the run's **Artifacts** section.

## Version 0.3.2

Integrates the supplied Blockbench saddlebag model and restores wolf-side client rendering. The main pouch fabric is dyed through the vanilla item tint source.
