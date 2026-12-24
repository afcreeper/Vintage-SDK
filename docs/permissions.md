# Capabilities and permissions

Mods declare capabilities in the `permissions` property of their descriptor. Vintage only grants requested capabilities that are also allowed by the local game policy. Accessing a capability without a grant can throw `SecurityException`. This is API-level capability gating, not a JVM security boundary: do not treat untrusted mod bytecode as sandboxed.

The implementation recognizes:

`events`, `world`, `content`, `graphics`, `graphics.opengl`, `assets`, `input`, `ui`, `storage`, and `network`.

The game's `config/vintage-permissions.properties` uses one property per mod ID. For example:

```properties
hello-vintage=events,input
another-mod=events,!world
```

Only requested capabilities named in the policy are granted; `!name` explicitly denies that capability. The recognized `network` permission does not correspond to a network method in the inspected public `VintageContext` API. Do not assume a network API exists.

Request only capabilities the mod uses, explain the reason in your documentation, and expect users to review grants. Permission enforcement exists in the implementation, but it has not been evaluated as a security sandbox.
