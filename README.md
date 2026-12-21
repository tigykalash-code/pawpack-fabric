# PawPack

A Fabric mod for Minecraft 26.3 that adds a wearable, dyeable pair of side backpacks with 27-slot storage to tamed wolves.

## Features

- Equip a backpack on a tamed wolf you own.
- The backpack opens as a 27-slot inventory with Shift + right-click using an empty hand.
- Two miniature chest-shaped packs appear low on the wolf's left and right flanks.
- The packs follow the wolf's animated upper body, including the sitting pose.
- Dye the backpack with any of the 16 standard Minecraft dyes. One dye in the crafting grid gives its matching color; multiple dyes are mixed by Minecraft.
- Remove the backpack with shears only after all 27 slots are empty. The warning is: "Сначала освободите рюкзак собаки".
- The backpack's color is preserved when equipping it, removing it, or dropping it when the wolf dies.
- Empty-hand right-click without Shift is left to vanilla wolf sit/stand behaviour.

## Build

Requires Java 25 and Gradle 9.9. In the repository root, run:

```sh
gradle --no-daemon clean build
```

The JAR is generated in `build/libs/`. GitHub Actions builds it on pushes to `main`, pull requests and manual dispatch; download the JAR from the run's **Artifacts** section.

## Version 0.2.1

Moves the two miniature chest models down onto the wolf's flanks and attaches them to the animated upper-body model part, so they follow sitting and movement poses. Replaces the old bag geometry with a more traditional wooden chest silhouette, lid, dark trim and gold latch while retaining dyeable body panels.
