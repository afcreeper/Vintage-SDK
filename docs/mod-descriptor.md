# Java mod metadata

Package a UTF-8 JSON file named `pack.mcmeta` at the root of the Java mod JAR.

Required structure:

```json
{
  "pack": {
    "pack_format": 1,
    "description": "Short description shown by Vintage"
  },
  "mod": {
    "id": "example-mod",
    "name": "Example Mod",
    "version": "1.0.0",
    "main": "example.ExampleMod",
    "permissions": ["events", "input"],
    "depends": []
  }
}
```

The `pack` object follows Minecraft-style pack metadata conventions. Vintage-specific fields live in the `mod` object. `pack_format` must be a positive integer. The mod's `id`, `name`, `version`, and Java `main` must be non-empty. The ID accepts 1–64 ASCII letters, digits, dot, underscore, or hyphen, and cannot be `.` or `..`. The main class must be publicly accessible, have a public no-argument constructor, and implement `VintageMod`.

`permissions` and `depends` are arrays of strings. Unknown permission names invalidate the descriptor. Dependencies must be installed and loaded first. Vintage still reads the older `META-INF/vintage.mod` Java-properties descriptor for backwards compatibility, but new mods should use `pack.mcmeta`.

JavaScript mods do not use this JAR descriptor. They use a companion file named `<script>.js.properties`; see [JavaScript mods](javascript-mods.md).
