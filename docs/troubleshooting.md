# Troubleshooting

## Maven returns 401 or cannot resolve `vintage-loader:1.0.0`

The current Vintage workflow targets GitHub Packages under the private `afcreeper/vintage` repository. Anonymous access returned HTTP 401 during SDK setup. Do not put a personal token in a public POM, workflow, or mod project. The upstream owner must publish a public API-only artifact to an endpoint that allows anonymous downloads before external Maven builds can work.

## A mod fails descriptor validation

For a Java JAR, verify `META-INF/vintage.mod` is at the JAR root and that `id`, `name`, `version`, and `main` are non-empty. Confirm `main` names a public no-argument-instantiable class implementing `VintageMod`. Check that comma-separated capabilities are recognized and that `depends` IDs are installed.

## A capability call is denied

Declare the capability in the mod descriptor and ask the game administrator to grant it in `config/vintage-permissions.properties`. A declared request alone does not grant access.

## A JavaScript mod does not load

Place the `.js` file directly in `<game-directory>/mods/scripts/`. Name its descriptor `<script-name>.js.properties`. The runtime needs an installed JSR-223 JavaScript engine; Vintage reports an error when none is available.

## RubyDung-Mod compatibility

RubyDung-Mod uses these intended public API types: `VintageBlockDefinition`, `VintageContext`, `VintageEventListener`, `VintageGraphics`, `VintageInput`, `VintageItemDefinition`, `VintageMod`, `VintagePlayerAccess`, `VintageRegistry`, `VintageScreen`, `VintageScreenManager`, and `VintageWorldAccess`.

It also imports or references implementation classes that are not supported public APIs: `vintage.loader.Vintage`, `VintageGameHooks`, and `VintageKeybindManager` (including `VintageKeybindManager.BindingInfo`). Its source calls `VintageGameHooks.blockInteract`, consumes `VintageGameHooks.HudRenderEvent` and `BlockChangeEvent`, and reads internal keybind data via `Vintage.getKeybinds()`. These dependencies can break when the loader implementation changes. RubyDung-Mod's Maven POM also points at the private Vintage GitHub Packages endpoint.

The public API currently has no equivalent typed block-interaction/HUD/block-change payload contract or public global keybind listing/rebind API. Keep RubyDung-Mod unchanged for now; a follow-up API design would need stable typed event payloads and an intentional keybind inspection surface before those usages can be migrated. This SDK setup does not modify that repository.
