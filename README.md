# Vintage SDK

Public documentation and examples for third-party Vintage mod developers.

> **Distribution status:** The configured Maven coordinate is `dev.afcreeper:vintage-loader:1.0.0`, but its current GitHub Packages endpoint requires authentication (anonymous requests return HTTP 401). The current Vintage build also packages the loader implementation alongside the API. Do not copy that JAR into a mod or redistribute it from this repository. A public, API-only artifact and package-visibility change are still required before an external developer can resolve the dependency.

## What belongs here

This repository contains developer-facing docs and example source. It does not contain Vintage's source, runtime, original RubyDung prototype JAR, or credentials. Vintage must be installed separately in the game directory.

The intended mod-facing API is the `vintage.api` package (`VintageMod`, `VintageContext`, `VintageEventListener`, registries, world/player views, input, screens, and graphics). Classes in `vintage.loader` are implementation details and are not a supported dependency for mods. The current compiled runtime includes both packages; see [API status](docs/getting-started.md#api-and-distribution-status) and [RubyDung compatibility](docs/troubleshooting.md#rubydung-mod-compatibility).

## Build the Java example

The example is a Java 8 Maven project and declares Vintage as a `provided` dependency:

```sh
mvn -f examples/java-example/pom.xml package
```

This command currently requires the Vintage package to be made publicly readable. It will not work for an unauthenticated external developer until the distribution blocker above is resolved. The example JAR deliberately does not bundle Vintage classes.

See [Getting started](docs/getting-started.md), [Installation](docs/installation.md), [Java mods](docs/java-mods.md), and the [Java example](examples/java-example/README.md).

## JavaScript example

The JavaScript example is a script plus a sibling `.js.properties` descriptor, not a Java mod JAR. Vintage needs a JSR-223 JavaScript engine at runtime. See [JavaScript mods](docs/javascript-mods.md) and [the example files](examples/javascript-example/).

## Documentation

- [Getting started](docs/getting-started.md)
- [Installation](docs/installation.md)
- [Mod descriptor](docs/mod-descriptor.md)
- [Java mods](docs/java-mods.md)
- [JavaScript mods](docs/javascript-mods.md)
- [Events](docs/events.md)
- [Blocks and items](docs/blocks-and-items.md)
- [Screens and graphics](docs/screens-and-graphics.md)
- [World access](docs/world-access.md)
- [Permissions](docs/permissions.md)
- [Troubleshooting](docs/troubleshooting.md)

## Licensing

- Source code and example code: [MIT License](LICENSE).
- Documentation: [CC BY 4.0](docs/LICENSE.md).

Documentation reflects the checked Vintage implementation and its tests, not a promise of live-game compatibility. The upstream wiki URL was not available during this setup; no wiki claims were assumed.
