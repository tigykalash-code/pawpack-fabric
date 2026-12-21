# PawPack

A Fabric mod for Minecraft 26.3 that adds a wearable 27-slot backpack to tamed wolves.

## Controls

- Right-click your tamed wolf while holding a backpack to equip it.
- Shift + right-click with an empty hand to open the 27-slot backpack.
- Right-click with shears to remove the backpack when all 27 slots are empty.
- Empty-hand right-click without Shift is left to vanilla wolf sit/stand behaviour.

## Build

Requires Java 25. In the repository root, run:

```sh
gradle --no-daemon clean build
```

The JAR is generated in `build/libs/`.

GitHub Actions builds the project on every push to `main`, pull request and manual dispatch. Download the JAR from the workflow run's **Artifacts** section.

## Status

Initial development implementation. CI compilation and an in-game test are still required before treating the mod as release-ready.
