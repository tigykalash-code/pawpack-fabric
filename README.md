# PawPack

A Fabric mod for Minecraft 26.3 that adds a wearable 27-slot backpack to tamed wolves.

## Controls

- Right-click your tamed wolf while holding a backpack to equip it.
- Shift + right-click with an empty hand to open the 27-slot backpack.
- Right-click with shears to remove the backpack when all 27 slots are empty.
- Empty-hand right-click without Shift is left to vanilla wolf sit/stand behaviour.

## Build

Requires Java 25 and Gradle 9.9. In the repository root, run:

```sh
gradle --no-daemon clean build
```

The JAR is generated in `build/libs/`. GitHub Actions builds it on pushes to `main`, pull requests and manual dispatch; download the JAR from the run's **Artifacts** section.

## Version 0.1.2

Fixes the backpack crafting recipe for Minecraft 26.3 by using the current string-based ingredient format. The item, persistent 27-slot storage and wolf interactions remain enabled.

The optional client renderer and its mixins are still temporarily disabled while their runtime behavior is tested. The backpack item will not be rendered on the wolf's back in this diagnostic build.
