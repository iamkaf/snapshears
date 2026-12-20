# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

See the full changelog at https://github.com/iamkaf/snapshears

## 5.6.0

### Changed

- Ported to Minecraft 26.4.1.

## 5.5.0

### Added

- Added Forge support for Minecraft 26.4.

## 5.4.0

### Changed

- Ported to Minecraft 26.4.

## 5.3.1

### Fixed

- NeoForge 1.21.1: SnapShears works with NeoForge 21.1.62 and newer again. 5.3.0 required NeoForge 21.1.268, which launchers don't offer yet.

## 5.3.0

### Added

- Forge: The Config button in the mod list now opens the config screen.

### Changed

- Ported to Minecraft 1.21.1.

## 5.2.0

### Changed

- Ported to Minecraft 26.3.

## 5.1.0

### Added

- Sneaking while snapping sheep now narrows the burst to the selected wool color.

### Changed

- Ported to Minecraft 1.21.11, 26.1, 26.1.1, 26.1.2, and 26.2.
- Improved the configuration screen with clearer categories, labels, and help text.

## 5.0.0

### Added

- Ported to Minecraft 26.1 for Fabric and NeoForge.
- Added configs for the shearing radius, bonus wool, and same-color snapping.

## 4.0.0

### Changed

- Ported to Minecraft 1.21.11.
- **Forge support is temporarily disabled** until ForgeGradle supports Gradle 9.

## 3.0.0

### Changed

- Ported to Minecraft 1.21.10.

## 2.0.0

### Added

- Added a `/snapshears` command to see the mod version and a `/snapshears reload` command to reload the config file.

### Changed

- Rewritten mod in a multiloader format.

## 1.2.1

### Fixed

- FORGE and NEOFORGE: Fixed a bug preventing interactions with entities.

## 1.2.0

### Added

- Added a config file so you can configure which items are considered shears. Shears and `#c:tools/shear` by default.

## 1.1.0

### Changed

- Updated the mod's build system to add support for Forge

### Fixed

- Fixed some instances of duplicate drops

## 1.0.1

### Fixed

- Neoforge: Fixed the event handler on neoforge

## 1.0.0

### Added

- Initial Release

## Types of changes

- `Added` for new features.
- `Changed` for changes in existing functionality.
- `Deprecated` for soon-to-be removed features.
- `Removed` for now removed features.
- `Fixed` for any bug fixes.
- `Security` in case of vulnerabilities.
