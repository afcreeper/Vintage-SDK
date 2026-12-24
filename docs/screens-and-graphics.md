# Screens and graphics

With the `ui` capability, `VintageContext.screens()` exposes screen registration, opening, closing, and current-screen queries. Implement `VintageScreen.render(VintageGraphics, int mouseX, int mouseY, float partialTicks)`; optional callbacks cover open/close, resize, tick, keyboard, mouse, and whether the screen pauses the game.

`VintageContext.graphics()` requires `graphics` or `graphics.opengl`. `VintageGraphics` includes 2D setup/teardown, rectangle and line drawing, textured rectangles, and text measurement/drawing. Texture loading requires `assets`; OpenGL upload requires both `assets` and `graphics.opengl`.

These calls are implemented in the API/runtime, but rendering and input behavior have not been validated in a live game. Do not depend on internal screen registries or renderer hooks in `vintage.loader`.
