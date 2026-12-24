# World and player access

The `world` capability enables `VintageContext.hasWorld()`, `hasPlayer()`, `world()`, and `player()`. The returned `VintageWorldAccess` and `VintagePlayerAccess` wrap the active prototype objects. World methods include block ID reads/writes, solidity and brightness queries, dimensions, save/load, block-array copy/update, and change notification. Player methods include position, rotation, velocity, eye height, and ground-state access.

These access wrappers adapt prototype objects through reflective field and method access. Their behavior can depend on the exact game build and mapping; the API does not guarantee compatibility with arbitrary RubyDung versions. World and player integration is implemented but has not been verified in a live game as part of this SDK setup. Do not use the underlying `getHandle()` object as a stable API.
