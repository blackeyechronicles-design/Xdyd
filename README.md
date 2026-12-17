# Watcher — Forge 1.20.1

An original starter creature mod. It does not contain copied Stalker Entity code.

## Target
- Minecraft Java 1.20.1
- Minecraft Forge 47.3.19
- Java 17
- GeckoLib Forge 4.7.1

## Current prototype
- Registered `watcher:watcher` monster entity
- 46 health, custom attributes
- Looks for nearby players and pursues them
- Wanders and looks around when idle
- GeckoLib geometry and idle/walk animations

Spawn it in a world with:
`/summon watcher:watcher`

## Build
Use Java 17 and Gradle 8.8:
`gradle build`

The mod jar will be in `build/libs/`.

## Phone-friendly build
Upload this project to a GitHub repository. The included GitHub Actions workflow builds it automatically. Download the `Watcher-mod-jar` artifact from the workflow run. The output is a Forge mod jar, not a standalone game.

## Important
This is a first playable prototype, not the final adaptive/neural AI. It currently uses Minecraft's goal-based AI. The next development step is a persistent observation/memory system and more detailed custom model/animations.
