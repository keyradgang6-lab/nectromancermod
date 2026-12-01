# The Last Necromancer

A Fabric mod project targeting **Minecraft Java Edition 1.21.1** and **Java 21**.

## Phase 1 status

Phase 1 establishes the buildable mod shell and clean client/common/server boundaries.

Implemented:
- Fabric mod metadata and common/client entrypoints
- Central content registration boundary
- Server lifecycle event hooks
- Networking architecture boundary and server-authority rules
- Gradle/Loom build configuration
- Resource namespaces and English language file

Not implemented yet:
- Cinematic, player progression, mana/souls, abilities, entities, quests, bosses,
  structures, equipment, custom screens, models, textures or sound assets.
  These belong to later phases and are not represented as finished features.

## Requirements

- JDK 21
- Internet connection for Gradle to download Minecraft, mappings and Fabric dependencies
- Gradle 8.10.2 (or generate the wrapper as described below)

## Build

If you have Gradle installed:

```bash
gradle wrapper --gradle-version 8.10.2
./gradlew build
```

On Windows:

```bat
gradle wrapper --gradle-version 8.10.2
gradlew.bat build
```

The remapped mod JAR will be in `build/libs/` (normally the file without `-dev`).

## Run the development client

```bash
./gradlew runClient
```

A development server can be launched with:

```bash
./gradlew runServer
```

## Install a built JAR

Copy the remapped JAR from `build/libs/` into the `mods` folder of a Minecraft
1.21.1 Fabric installation that also has Fabric API installed.

## Project layout

```text
src/main/java/dev/lastnecromancer/
  LastNecromancer.java          common entrypoint
  LastNecromancerClient.java    client entrypoint
  ModContent.java              registration boundary
  ModEvents.java               server lifecycle hooks
  ModNetworking.java           networking boundary
  ClientContent.java            client registration boundary
src/main/resources/
  fabric.mod.json
  assets/lastnecromancer/
  data/lastnecromancer/
```

## Multiplayer design rule

Progression and combat outcomes will be server-authoritative. Client packets will
express player intent only; the server will validate costs, cooldowns, range,
ownership, capacity and quest requirements before applying gameplay changes.

## Phase 1 validation record

- Resource JSON files: parsed successfully.
- Source archive: ZIP integrity check passed.
- Gradle compilation: **not run** in the generation environment because no system
  Gradle installation or Gradle wrapper JAR was available. This is an environment
  limitation, not a successful build claim.
- No compiled mod JAR is included in this phase.
