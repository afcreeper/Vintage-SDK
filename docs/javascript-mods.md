# JavaScript mods

The loader scans loose `*.js` files in the game's `mods/scripts/` directory. For `sample.js`, it reads optional metadata from `sample.js.properties` in the same directory. The script is evaluated by a JSR-223 engine exposed as the global `Vintage` bridge.

```javascript
Vintage.registerKeybind("sample.hello", "Log a greeting", 24, 0);
Vintage.on("game.tick", function (game) {
    if (Vintage.isKeybindPressed("sample.hello")) {
        Vintage.log("Hello from Vintage.");
    }
});
```

Example `sample.js.properties`:

```properties
id=sample-js
name=Sample JavaScript Mod
version=1.0.0
permissions=events,input
```

The `events` and `input` capabilities are required for these operations. The descriptor supports the same required identity metadata as Java mods (with `id`, `name`, and `version` defaults derived from the filename if omitted); it does not use a Java `main` property.

The loader reports a mod as failed if no JSR-223 JavaScript engine is installed. Java 8 includes Nashorn; other Java runtimes need a compatible engine. The available smoke tests are not live-game verification. See [`examples/javascript-example`](../examples/javascript-example/).
