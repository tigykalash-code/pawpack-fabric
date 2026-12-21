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

## Version 0.1.1

This diagnostic hotfix keeps the backpack item, persistent 27-slot storage and wolf interactions, but temporarily disables the optional client renderer and its mixins while startup/world creation is tested. The item will not be rendered on the wolf's back in this build. Re-enable the renderer only after runtime verification.
