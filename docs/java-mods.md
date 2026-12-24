# Java mods

Implement `vintage.api.VintageMod` and its `onInitialize(VintageContext)` method. Vintage creates the mod with a no-argument constructor, then calls the entry point with a mod-scoped context.

```java
package example;

import vintage.api.VintageContext;
import vintage.api.VintageMod;

public final class ExampleMod implements VintageMod {
    @Override
    public void onInitialize(final VintageContext context) {
        context.registerKeybind("example.hello", "Log a greeting", 24, 0);
        context.on("game.tick", data -> {
            if (context.isKeybindPressed("example.hello")) {
                context.log("Hello from Vintage.");
            }
        });
    }
}
```

Declare the required capabilities in the `permissions` array in the root `pack.mcmeta` file, use Java 8-compatible bytecode, and depend on `dev.afcreeper:vintage-loader:1.0.0` with `provided` scope. The artifact is not currently public to anonymous Maven clients; the code sample can only be compiled after that distribution is fixed.

Do not import `vintage.loader.*`. Do not bundle the compile-time dependency. See the complete [Java example](../examples/java-example/).
