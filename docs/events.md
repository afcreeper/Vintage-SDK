# Events

Register callbacks through `VintageContext.on(String, VintageEventListener)`. Event access requires the `events` capability. Callbacks receive an `Object`; the public API does not expose a stable typed payload contract for every hook. Do not cast payloads to `vintage.loader` event classes.

The inspected Vintage runtime and game-hook implementation emit these identifiers:

| Area | Identifiers |
| --- | --- |
| Loader/game lifecycle | `startup`, `game.started`, `game.initialized`, `game.stopping` |
| Game tick | `game.tick`, `game.tick.start`, `game.tick.end` |
| Game render | `game.render`, `game.render.before`, `game.render.after` |
| World lifecycle | `world.created`, `world.loaded`, `world.unloaded`, `world.tick`, `world.load.before`, `world.load.after`, `world.save.before`, `world.save.after` |
| World rendering | `world.render.before`, `world.render.after`, `world.render.3d`, `hud.render` |
| Player | `player.update.start`, `player.update.end`, `player.move` |
| Blocks and items | `block.changed`, `block.render.before`, `block.render.after`, `block.interact`, `block.break`, `block.place`, `item.use` |
| Input and screens | `input.mouse`, `input.key`, `screen.open`, `screen.close`, `screen.render` |

These names are implementation evidence, not a versioned compatibility guarantee. The upstream tests use fixtures; the event hooks and their payload timing have not been verified in a live game. Subscribe only to events your target Vintage version actually emits.

`VintageContext.fire(String, Object)` is also available to emit events and requires `events`. It does not make an arbitrary event a loader lifecycle hook.
