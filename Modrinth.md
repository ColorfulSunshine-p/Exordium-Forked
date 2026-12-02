# Exordium Forked

__Render the GUI and screens at a lower framerate to speed up what's really important: the world rendering.__

Forked and maintained by [ColorfulSunshine-p](https://github.com/ColorfulSunshine-p), based on
[Exordium](https://github.com/tr7zw/Exordium).

## Credit to

- tr7zw — original author of Exordium ([GitHub](https://github.com/tr7zw/Exordium), [Modrinth](https://modrinth.com/mod/exordium)).

Renders the GUI at a lower fixed framerate (configurable in the settings), freeing CPU and GPU
time for world rendering. Client-side, Fabric only.

## Supported versions

- Minecraft 26.1 (Fabric)
- Minecraft 26.2 (Fabric)
- Minecraft 26.3 (Fabric)

Minecraft 26.4 is not supported while it is a pre-release. Original Exordium is incompatible and
must not be installed alongside this fork.

## Features

- Render the GUI at a lower framerate (configurable)
- Buffer full-screen name tags to reduce draw calls
- Configurable through ModMenu

## Compatibility

This is still work in progress; visual issues with other GUI mods are possible.

Affected vanilla UI: overlays (except Vignette), hotbar, crosshair, boss bars, F3 debug screen,
titles, scoreboard, chat.

Known incompatible: VulkanMod.

## Building

See the repository [README](https://github.com/ColorfulSunshine-p/Exordium-Forked#building).
Requires JDK 25; `gradlecw.bat build` (Windows) or `./gradlecw build` (Linux/macOS).

## License

`GPL-3.0-only`. Upstream code is credited in the "Credit to" section; fork modifications © 2026 ColorfulSunshine-p.
