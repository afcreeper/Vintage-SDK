# Installation

Vintage is a separate runtime prerequisite; an SDK dependency only helps compile a mod. Install Vintage using its supported installer and target game installation before adding mods. Keep the original RubyDung prototype JAR untouched.

For Java mods, copy the built mod JAR to:

```text
<game-directory>/mods/Vintage/<your-mod>.jar
```

The loader also scans JARs directly under `mods/`. JavaScript mods are loose files: put `name.js` and its optional `name.js.properties` beside each other in `<game-directory>/mods/scripts/`.

Never shade or bundle `vintage.api` or `vintage.loader` classes into your mod. Keep the Vintage dependency at Maven `provided` scope. Runtime implementation classes are supplied by the separately installed loader.

The Maven package is not currently anonymous-public, so an external developer cannot yet resolve the documented coordinate. See [API and distribution status](getting-started.md#api-and-distribution-status) before attempting the Java build.
