# PawPack

Fabric mod for Minecraft 26.3: wearable storage backpack for tamed wolves.

## Controls
- Right-click a tamed wolf with the backpack to equip it.
- Shift + right-click with an empty hand to open the 27-slot backpack.
- Right-click with shears to remove an empty backpack.
- Normal empty-hand right-click is left to vanilla (sit/stand).

## Source and builds
The Gradle project is stored in [pawpack-fabric-source.tar.gz.base64](pawpack-fabric-source.tar.gz.base64). Decode and extract it, then build with Java 25 and Gradle 9.6.0:

```sh
base64 --decode pawpack-fabric-source.tar.gz.base64 | tar -xz
cd pawpack-fabric
gradle --no-daemon clean build
```

The GitHub Actions workflow validates and extracts the archive, builds the mod on pushes to `main`, pull requests, and manual dispatch, then publishes the JAR in the run's **Artifacts** section.

## Project status
Initial implementation snapshot. CI compilation and an in-game test are still required before considering this a release build.
