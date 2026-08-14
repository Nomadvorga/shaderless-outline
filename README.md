# Shaderless Outline

Client-side Fabric mod that replaces Minecraft's vanilla glowing blur with a sharp, shaderless entity silhouette outline.

## Supported versions

- Minecraft 1.21.4
- Minecraft 1.21.11

Each version is a separate Gradle project: [`1.21.4`](1.21.4) and [`1.21.11`](1.21.11).

## Features

- Activates only for entities with the vanilla `Glowing` effect.
- Draws the entity model rather than its hitbox; remains visible through blocks and the first-person hand.
- RGB color and thickness are configured in Mod Menu.
- Thickness supports 1.0 to 10.0 pixels in 0.5-pixel steps.
- Replaces the vanilla outline pass, so the vanilla blur is not rendered a second time.

## Build

Use Java 21. From either version folder:

```powershell
.\gradlew.bat build
```

The resulting mod JAR is placed in `build\libs`.

## License

CC0-1.0. See the `LICENSE` file in each version folder.
