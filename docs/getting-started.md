# Getting started

## API and distribution status

The intended mod-facing types are in `vintage.api`. Their current entry points include `VintageMod.onInitialize(VintageContext)`, `VintageContext.on(String, VintageEventListener)`, `registerKeybind`, and `isKeybindPressed`. `VintageContext` also exposes input, world/player views, registries, screens, graphics, textures, and mod storage behind requested and granted capabilities. The source describes this context as a small stable API, but no separately versioned public API artifact is currently available; use the documented `vintage.api` types and do not assume implementation packages are stable.

Do not use `vintage.loader.*` classes from a mod. Those are loader internals, even though Java visibility makes some of them accessible today. The current compiled runtime JAR contains 14 `vintage/api` class files and 66 `vintage/loader` class files; it is not an API-only SDK artifact.

The declared Maven dependency is:

```xml
<dependency>
  <groupId>dev.afcreeper</groupId>
  <artifactId>vintage-loader</artifactId>
  <version>1.0.0</version>
  <scope>provided</scope>
</dependency>
```

The upstream build publishes to GitHub Packages at `https://maven.pkg.github.com/afcreeper/vintage`, and its current workflow labels this dependency private. Anonymous access to the version `1.0.0` POM returned HTTP 401 during setup. This means the dependency is not presently usable by unauthenticated third-party developers. Do not embed Vintage or include a private token in a public project as a workaround.

## Not yet available or not verified

- There is no public API-only artifact today. The clean separation would publish a new API-only artifact (for example, `dev.afcreeper:vintage-api`) and make the private runtime depend on that contract; that coordinate is a proposal, not an existing package. Do not publish the current full loader JAR as the SDK.
- A `network` permission is recognized, but the inspected public context has no network operations.
- Event payloads have no stable public typed contract for all hook events.
- Hook, game-world, input, content, screen, and graphics behavior has not been verified in a live game. Upstream tests use fixtures.

Required private-repository release work is not performed here: separate API contracts from implementation, build and inspect the API-only JAR, publish it through the private repository's workflow, and set its GitHub Packages visibility to public. Keep source private and secrets in GitHub Actions settings. Update the example coordinate and CI only after anonymous artifact retrieval succeeds.

## First Java mod

1. Install Vintage separately into the game installation.
2. Create a Java 8 Maven project with the dependency above in `provided` scope.
3. Implement `vintage.api.VintageMod` and name the class in `META-INF/vintage.mod`.
4. Build the JAR and verify that it has no `vintage/api/*.class` or `vintage/loader/*.class`.
5. Copy the mod JAR to `<game-directory>/mods/Vintage/`.

The example project's source, Maven configuration, and descriptor are in [`examples/java-example`](../examples/java-example/). Its build is blocked until the package distribution becomes public.

## Verification scope

The implementation and available test fixtures were inspected. The current upstream JAR was built and confirmed to include both API and loader implementation classes. The loader's repository tests are automation/test-fixture coverage, not verification in a live game. Hook-driven events, input, world, UI, and rendering behavior must be treated as unverified in a live game until tested against the supported runtime and prototype JAR.

## API-only distribution needed

The clean distribution is a separately versioned API artifact containing only stable `vintage.api` contracts and documentation. Keep implementation, bootstrap, transformer, installer, and game integration classes in the private runtime. The runtime can depend on that API module; mods compile against the API artifact with `provided` scope while Vintage supplies its implementation at runtime. Publish that API artifact from a package endpoint that permits anonymous downloads, then update the example dependency and CI. The current full runtime JAR should not be mirrored as a public SDK.
