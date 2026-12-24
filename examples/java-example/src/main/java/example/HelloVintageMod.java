package example;

import vintage.api.VintageContext;
import vintage.api.VintageMod;

public final class HelloVintageMod implements VintageMod {
    @Override
    public void onInitialize(final VintageContext context) {
        context.registerKeybind("hello-vintage.greeting", "Log a greeting", 24, 0);
        context.on("game.initialized", data -> context.log("The game initialized."));
        context.on("game.tick", data -> {
            if (context.isKeybindPressed("hello-vintage.greeting")) {
                context.log("Hello from a Vintage mod.");
            }
        });
    }
}
