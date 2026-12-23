# Wool MDK

A mod development kit for creating **Legacy Fabric Minecraft mods** using Wool.

Wool provides a modern Gradle 8 development workflow for legacy Minecraft versions with full Java 8 compatibility.

> **Default Configuration:** This MDK is preconfigured for Minecraft 1.8.9,
> but Wool supports multiple Legacy Fabric Minecraft versions. You can
> change the Minecraft version, Fabric Loader version, and Yarn mappings
> in `gradle.properties` to target another supported version.

## Features

- Legacy Minecraft development support (all Legacy Fabric versions).
- Fabric Loader integration.
- Yarn mappings support.
- `modImplementation` dependency configuration.
- Mixin support.
- Automatic mod and access widener remapping.
- Java 8 and Gradle 8 compatibility.

## Getting Started

### Requirements

- Java 8 JDK
- Gradle 8

### Installation

1. Download or clone this repository.
2. Open the project in your preferred IDE.
3. Configure your Wool, Minecraft, Fabric Loader, and Yarn mapping versions in `gradle.properties`.
4. Add your mod dependencies to `build.gradle`.
5. Run the Gradle `setupDecompWorkspace` or `runClient` task.

## Adding Dependencies

Use `modImplementation` to declare mod dependencies:

```groovy
dependencies {
    modImplementation "group:artifact:version"
}
```

Wool automatically resolves, remaps, and caches mod dependencies for your development environment.

## Project Structure

```text
ExampleMod/
├── gradle/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
├── build.gradle
├── gradle.properties
└── settings.gradle
```

## License

This MDK template is released into the public domain under [The Unlicense](LICENSE).

Feel free to replace the `LICENSE` file and `"license"` field in `fabric.mod.json` with whatever license you choose for your own mod.
