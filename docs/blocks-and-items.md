# Blocks and items

`VintageContext.registry()` returns a mod-scoped `VintageRegistry`; registry operations require the `content` capability. IDs use `namespace:path`, and the namespace must be the owning mod ID in lowercase.

`registerBlock(String id, String name, float hardness, String texturePath)` and `registerItem(String id, String name, int maxStackSize)` create standard definitions. The API also supports mod-defined subclasses of `VintageBlockDefinition` and `VintageItemDefinition`. A block definition exposes solidity/opacity and callbacks such as `onPlace`, `onBreak`, and `onInteract`; an item definition exposes `onUse`.

Texture paths refer to PNG assets under `mods/<modId>/textures/`. Content registration and game integration are present in the implementation, but live-game registration, rendering, collision, and interaction have not been verified here. Avoid depending on numeric prototype IDs unless you have tested the target game version; the registry's numeric-ID overload is explicitly tied to prototype tile IDs.
