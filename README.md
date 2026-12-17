# Vanilla QoL — Vanilla+Create Companion Mod & Modpack Guide

A small, vanilla-friendly quality of life Minecraft mod for Fabric, plus a step-by-step guide for building your own Vanilla+ Create modpack around it. It adds the classic home and teleport commands (/sethome, /home, /back, /spawn), tracks your last death position for the current session, and ships a soft white crosshair texture — everything kept deliberately vanilla-like so it fits alongside Create and its addons without changing the feel of the game.

## Features

| Command | Description |
|---------|-------------|
| `/sethome` | Save your current position as your home. |
| `/home` | Teleport back to your saved home. |
| `/back` | Teleport to your last death position. |
| `/spawn` | Teleport to the world spawn point. |

Also ships a soft, vanilla-like white crosshair texture.

> Note: home and death positions are stored in memory for the current server session and reset on restart.

## Install

1. Install the **Fabric Loader** for the supported Minecraft version (see https://fabricmc.net).
2. Drop the built jar into your `mods/` folder.
3. Launch the game — commands are available in any world (requires cheats/operator on servers).

## Use

1. In-game, run `/sethome` while standing where you want your home to be.
2. Run `/home` at any time to teleport back to that position.
3. If you die, run `/back` to return to your last death position.
4. Run `/spawn` to teleport to the world spawn point.

## Building the Vanilla+Create modpack (manual guide)

This jar is *not* a bundle of Create — a modpack is a set of separate mods you put in the same `mods/` folder. To assemble it yourself:

### 1. Pick loader & version
Use **Fabric** with the Minecraft version your chosen Create addon set supports. Create and most addons have both Fabric and NeoForge builds; stick to one loader.

### 2. Core mods
- **Fabric API** — required by nearly everything.
- **Create** (Fabric port) — the core: contraptions, rotation, automation.
- **Create: Steam & Rust / Additions / Crafts & Additions** — vanilla-like addons that extend Create without changing the feel.
- **Farmer's Delight (Refabricated)** or **Vanilla-style food mods** — vanilla-plus cooking.
- **Sodium + Lithium + Ferrite Core** — performance, invisible in gameplay.

### 3. Vanilla-like QoL
- This mod (`Vanilla QoL`) — /home, /back, /spawn.
- **AppleSkin** — food/hunger tooltips.
- **Mod Menu** — in-game mod list.
- **Jade** — what am I looking at, kept minimal.
- **Xaero's Minimap** (optional) — vanilla-styled.

### 4. Assemble
1. Make a new profile with Fabric Loader + matching Fabric API.
2. Drop all jars into `mods/`.
3. Never mix loader versions; check each mod's file page for the right build.
4. Test launch in a fresh world before adding more mods.

## Files of this project

- `src/main/java/.../VanillaQolMod.java` — entrypoint, command registration
- `src/main/java/.../HomeCommand.java`, `BackCommand.java`, `SpawnCommand.java` — commands
- `src/main/java/.../PlayerData.java` — per-player data store
- `src/main/java/.../Messages.java` — chat formatting helper
- `src/main/resources/assets/vanillaqol/` — lang file and crosshair texture

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/ef574b78-5d95-4e27-a1d2-28e8eb0cdb0a?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=ef574b78-5d95-4e27-a1d2-28e8eb0cdb0a
