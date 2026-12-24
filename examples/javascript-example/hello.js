Vintage.registerKeybind("hello-js.greeting", "Log a greeting", 24, 0);

Vintage.on("game.initialized", function (game) {
    Vintage.log("The game initialized.");
});

Vintage.on("game.tick", function (game) {
    if (Vintage.isKeybindPressed("hello-js.greeting")) {
        Vintage.log("Hello from a Vintage JavaScript mod.");
    }
});
