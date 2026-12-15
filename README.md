# VeinMiner XD

Fabric mod project for Minecraft Java 1.21.11 (Java 21).

## Features
- Mines connected blocks of the same ore after the player breaks one.
- No artificial block-count cap.
- Uses the held tool's loot context for extra ore drops (including Fortune / Silk Touch where supported).
- Attempts to insert extra drops into the player's inventory; overflow drops at the mined block.
- The originally mined block uses Minecraft's normal break/drop behavior.

## Build the JAR
This is source code, not a ready-to-install mod JAR. The JAR must be built first.

### Easiest route from a phone (GitHub Actions)
1. Create a new empty repository on GitHub named `VeinMiner-XD`.
2. Upload the contents of this project folder to the repository (make sure `.github/workflows/build.yml` is included).
3. Open the repository's **Actions** tab and run **Build VeinMiner XD** (or wait for the build after uploading to `main`).
4. Open the successful workflow run, scroll to **Artifacts**, and download `VeinMiner-XD-1.0.0`.
5. Extract the downloaded artifact ZIP. The mod JAR inside `build/libs` is the file to put in the Minecraft `mods` folder.

### Build locally
Requires JDK 21 and Gradle. Run:

```sh
gradle build
```

The JAR is generated in `build/libs/`.

## Notes
- The project has not yet been compiled or tested in-game in this environment.
- Very large connected veins may cause a brief performance spike because there is intentionally no block-count cap.
