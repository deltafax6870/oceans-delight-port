# Ocean's Delight for Minecraft 26.1.2

This is an unofficial NeoForge port of Ocean's Delight 1.0.4. It requires Minecraft 26.1.2, NeoForge 26.1.2.122 or newer in the 26.1.2 line, Java 25, and a compatible Farmer's Delight build. The integration checks used Farmer's Delight 1.3.3-fix8 for 26.1.2.

The port preserves the original content and adds the current item definitions, food components, loot modifier, recipe and model formats. Food effects, serving bowls, the guardian soup feast, and all four entity loot integrations are exercised by the isolated server checks. The original author and project are credited in `CREDITS.md` and `LICENSE`.

## Build and validation

Place the compatible Farmer's Delight JAR in the ignored `.local-deps/` directory, select Java 25, and run `./gradlew build`. Asset preparation for test clients also needs Java 21 discoverable by Gradle. Use `./gradlew runData` to regenerate models, tags, language and recipes.

The optional `-PportVerify` run configuration adds a separate validation mod that is excluded from the production JAR. Its dedicated-server run uses a disposable world and performs registration, recipe, food, feast and loot checks. Its client run checks item models and block-state textures. Configure test server binding and EULA acceptance in the ignored local run directory before use.

A successful isolated test does not replace a multiplayer test with the actual server's complete mod pack. Both client and server require this port and the compatible Farmer's Delight dependency.
