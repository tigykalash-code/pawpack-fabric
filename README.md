# PawPack

Fabric mod for Minecraft 26.3: wearable storage backpack for tamed wolves.

## Controls
- Right-click a tamed wolf with the backpack to equip it.
- Shift + right-click with an empty hand to open the 27-slot backpack.
- Right-click with shears to remove an empty backpack.
- Normal empty-hand right-click is left to vanilla (sit/stand).

## Source and builds
The complete Gradle project is included in [pawpack-fabric-source.tar.gz](pawpack-fabric-source.tar.gz).
Extract it, open the `pawpack-fabric` folder as a Gradle project, and build with Java 25 and Gradle 9.6.0:

```sh
tar -xzf pawpack-fabric-source.tar.gz
cd pawpack-fabric
gradle --no-daemon clean build
```

The GitHub Actions workflow builds this source on pushes to `main`, pull requests, and manual dispatch. Download the resulting JAR from the workflow run's **Artifacts** section.

## Project status
Initial implementation snapshot. CI compilation and an in-game test are still required before considering this a release build.
