# Hello Vintage (Java)

This project demonstrates the `VintageMod` entry point, a registered keybind, and event callbacks. Build it with:

```sh
mvn package
```

The command requires the `dev.afcreeper:vintage-loader:1.0.0` Maven package to be publicly readable. It is not currently anonymously available; see the repository README. Vintage is a `provided` dependency and must not be copied into this mod JAR.

After building, copy `target/hello-vintage-1.0.0-SNAPSHOT.jar` to `<game-directory>/mods/Vintage/`. Install Vintage separately first. The descriptor is packaged from `src/main/resources/META-INF/vintage.mod`.
