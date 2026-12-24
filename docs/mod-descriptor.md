# Java mod descriptor

Package a UTF-8/Java-properties file at the exact path `META-INF/vintage.mod` in the Java mod JAR.

Required properties:

```properties
id=example-mod
name=Example Mod
version=1.0.0
main=example.ExampleMod
```

Optional properties:

```properties
description=Short description shown by Vintage
permissions=events,input
depends=another-mod
```

`id`, `name`, `version`, and Java `main` must be non-empty. The ID accepts 1–64 ASCII letters, digits, dot, underscore, or hyphen, and cannot be `.` or `..`. The main class must be publicly accessible, have a public no-argument constructor, and implement `VintageMod`. `permissions` and `depends` are comma-separated values. Unknown permission names invalidate the descriptor. Dependencies must be installed and loaded first.

JavaScript mods do not use this JAR descriptor. They use a companion file named `<script>.js.properties`; see [JavaScript mods](javascript-mods.md).
