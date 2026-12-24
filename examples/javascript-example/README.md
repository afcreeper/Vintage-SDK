# Hello Vintage (JavaScript)

Vintage discovers JavaScript mods as loose `*.js` scripts in `<game-directory>/mods/scripts/` and reads optional metadata from a sibling file named `<script>.js.properties`. Copy both files into that directory. Do not rename the metadata file to `vintage.mod`; this is the script-specific format.

The script registers a keybind and listens for events through the `Vintage` bridge. It requires the `events` and `input` capabilities and a JSR-223 JavaScript engine at runtime. Java 8 includes Nashorn; other runtimes must provide a compatible engine.

This project is not compiled by Maven. The CI syntax-checks the script and archives the two files for download.
