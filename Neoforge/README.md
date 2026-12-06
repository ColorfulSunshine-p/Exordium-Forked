# Exordium Forked

**Render the HUD and screens at a lower framerate so the world gets the CPU/GPU headroom.**

`Exordium Forked` is a community fork of [Exordium](https://github.com/tr7zw/Exordium)
(also on [Modrinth](https://modrinth.com/mod/exordium)). It keeps the original idea —
buffer the GUI and re-present it at a configurable, lower FPS — while targeting **Fabric only**
and **Minecraft 26.x** (`26.1`, `26.2`, `26.3`).

This fork is a continuation, not an official upstream release. It is not affiliated with or
endorsed by the original author.

## Credit to

- tr7zw — original author of Exordium ([GitHub](https://github.com/tr7zw/Exordium), [Modrinth](https://modrinth.com/mod/exordium)).

## Supported versions

| Minecraft | Loader |
|-----------|--------|
| 26.1      | Fabric |
| 26.2      | Fabric |
| 26.3      | Fabric |

Minecraft 26.4 is intentionally excluded while it is still a pre-release ("Deep Freeze").
Older 1.21.x Forge/NeoForge/Fabric targets were removed from this fork.

You cannot install the original Exordium and Exordium Forked at the same time: the mod metadata
declares `"breaks": { "exordium": "*" }` and the Mixin config was renamed to avoid collisions.

## What it does

- Renders the in-game HUD at a lower, configurable framerate.
- Buffers full-screen name tags to cut down draw calls in busy lobbies.
- Client-side only.

Affected vanilla HUD elements: overlays (except Vignette), hotbar, crosshair, boss bars,
F3 debug screen, titles, scoreboard and chat.

Known incompatible: VulkanMod. Other GUI-replacing mods may need individual testing.

## Building

Requirements:

- **JDK 25** (Minecraft 26.x requires Java 25)
- Internet access on the first build (Gradle, Fabric API, Minecraft and the bundled helper libraries are downloaded)
- A Git work tree: `gradle-compose` runs `git add --chmod=+x ./gradlecw`. If you downloaded this
  as a plain folder without `.git`, run `git init && git add -A` once before building.

Windows:

```bat
gradlecw.bat build
```

Linux/macOS:

```sh
./gradlecw build
```

`gradlecw` first applies the `ProcessedModTemplate` replacements from `gradle-compose.yml`
and then runs Gradle for every version listed in `modern.json`.

The mod's display name is `Exordium Forked+26.x-fabric`. Its version string is
`2.1.3+26.x-fabric` — Modrinth rejects spaces in `version_number`, so the display name keeps
your wording while the version number stays upload-safe.

Use `build-release.bat` (Windows) or `./build-release.sh` (Linux/macOS) to build all three targets
and collect the jars together in `build/libs`:

```text
build/libs/Exordium.Forked+26.x-fabric-26.1-fabric.jar
build/libs/Exordium.Forked+26.x-fabric-26.2-fabric.jar
build/libs/Exordium.Forked+26.x-fabric-26.3-fabric.jar
```

They are separate jars because the bytecode and Mixin targets differ between 26.1 and 26.2/26.3;
each must be uploaded as its own Modrinth version with the matching 26.x game version selected.
Suggested `version_number` values for the three uploads are `2.1.3+26.1-fabric`,
`2.1.3+26.2-fabric` and `2.1.3+26.3-fabric`.

A plain `gradlecw.bat build` still works and leaves Gradle's own longer filenames under each
`versions/<version>/build/libs` folder.

To build a single version, append a Stonecutter task filter, for example:

```bat
gradlecw.bat :26.2-fabric:build
```

## Changelog

Version numbers follow upstream Exordium's `major.minor.patch` scheme; the `+26.x-fabric`
suffix identifies this fork and its targets.

### 2.1.3

- Fixed the HUD/inventory flicker seen right after joining a world. The buffered frame was
  being presented before the GUI was drawn into it, so most frames showed an empty buffer
  instead of the HUD regardless of the configured framerate cap.
- 26.2/26.3 now also redirect `GameRenderer.mainRenderTarget()` while capturing, matching
  the render target the vanilla GUI draw pass uses on those versions.
- Capture, pacing and render-target state are reset cleanly when a screen opens/closes or a
  new world is joined, so no stale frame is shown or drawn into the wrong target.
- Added a one-time update check: when joining a world, older installations get a clickable chat
  message linking to the Modrinth page. The check is silent if the project is unavailable.
- The config screen now applies changes on **Done**. While the mod is disabled, the FPS slider is
  shown greyed out and ignores input, and rendering returns fully to vanilla.

### 2.1.2

- Initial fork release for Fabric 26.1, 26.2 and 26.3.

## Configuration

The config file is `config/exordium.json` in the Minecraft instance directory (the file name is
kept from upstream for save compatibility). Options are available through ModMenu.

## Custom icon

Replace the placeholder icon at:

```text
src/main/resources/icon.png
```

It should be a 64x64 PNG. It is copied into the built jar as `icon.png`.

## Telemetry

This fork does not add crash reporting or telemetry, and does not call into any Sentry endpoint.
The upstream `TRansition`/`TRender` helper libraries are still bundled for config screens and
component translation; their own opt-in stacktrace setting is not enabled or configured here.

## License

**Exordium Forked is licensed under `GPL-3.0-only`.**

The original Exordium source is credited in the "Credit to" section and is used under the same
GPL-3.0 terms. The upstream `LICENSE` file is kept verbatim in this repository as requested; note that its text is the
GNU LGPL v3 document (which incorporates the GNU GPL v3 by reference). Project metadata and
this README declare the fork as `GPL-3.0-only`. Modified files carry a 2026 modification notice.
