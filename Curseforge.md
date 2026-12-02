# Exordium Forked

__Render the GUI and screens at a lower framerate to speed up what's really important: the world rendering.__

Forked and maintained by [ColorfulSunshine-p](https://github.com/ColorfulSunshine-p), based on
[Exordium](https://github.com/tr7zw/Exordium) by [tr7zw](https://github.com/tr7zw).

Renders the GUI at a lower fixed framerate (configurable in the settings), freeing CPU and GPU
time for world rendering. Client-side, Fabric only.

## Supported versions

- Minecraft 26.1 (Fabric)
- Minecraft 26.2 (Fabric)
- Minecraft 26.3 (Fabric)

Original Exordium must not be installed alongside this fork.

## Features

- Render the GUI at a lower framerate (configurable)
- Buffer full-screen name tags to reduce draw calls
- Configurable through ModMenu

## Compatibility

Work in progress: visual issues with other GUI mods are possible. Affected vanilla UI includes
overlays (except Vignette), hotbar, crosshair, boss bars, F3 debug screen, titles, scoreboard and
chat. Known incompatible: VulkanMod.

## License

`GPL-3.0-only`. Upstream code © tr7zw; fork modifications © 2026 ColorfulSunshine-p.
