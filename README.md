<div align="center">

# KibanNPCAddon

**An in-game NPC editor for [Kiban](https://docs.saki.gg).**

Create and customise NPCs on your Paper server through commands and an easy-to-use GUI.<br>
You'll never have to edit a config file again.

<br>

![Paper](https://img.shields.io/badge/Paper-1.21.11+-blue?style=flat-square)
![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk&logoColor=white)
![Requires Kiban](https://img.shields.io/badge/Requires-Kiban-purple?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)

</div>

---

## 🌟 Features

| | Feature | Description |
| :---: | --- | --- |
| 🖥️ | **In-game editor GUI** | Browse every NPC on the server and edit it from a menu |
| 👤 | **Skins** | Use any player's skin and pick which skin layers render (hat, jacket, sleeves, trousers, cape) |
| 🛡️ | **Equipment** | Give the NPC armour and held items, and choose which hand it uses |
| 🧍 | **Poses and animations** | Standing, crouching, lying down, swimming or gliding, plus animations |
| 💬 | **Hologram and description** | Edit the floating text above the NPC with the full hologram editor, or show a description under its name |
| 🖱️ | **Click commands** | Run commands when a player clicks the NPC |
| ✨ | **Behaviour** | Face towards players, glow in any colour, hit effects and immovable mode |
| 📦 | **Move tool** | Grab an NPC and place it somewhere new |

## 📋 Requirements

- [Paper](https://papermc.io) **1.21.11+**
- **Java 21**
- [Kiban](https://docs.saki.gg/getting-started/installation), which must be installed on the server

## 📥 Installation

1. Download **Kiban** and **KibanNPCAddon** from one of the links below.
2. Put both `.jar` files in your server's `plugins/` folder.
3. Restart the server.
4. Run `/npc editor` in-game to get started.

<div align="center">

<a href="#"><img src="https://img.shields.io/badge/Download-SpigotMC-ED8106?style=for-the-badge" alt="Download on SpigotMC"></a>
&nbsp;
<a href="#"><img src="https://img.shields.io/badge/Download-Modrinth-1BD96A?style=for-the-badge&logo=modrinth&logoColor=white" alt="Download on Modrinth"></a>

</div>

## 💬 Commands

> [!NOTE]
> Every command can also be run with `/npcs` in place of `/npc`.

| Command | Description | Permission |
| --- | --- | --- |
| `/npc editor` | Opens the NPC editor GUI | `kiban.command.npc.editor` |
| `/npc create <name>` | Creates an NPC at your location and opens its menu | `kiban.command.npc.create` |
| `/npc edit <name>` | Opens the edit menu for an NPC | `kiban.command.npc.edit` |

## 📖 Documentation

> [!TIP]
> The full guide to Kiban NPCs covers skins, equipment, poses and the API.

<div align="center">

<a href="https://docs.saki.gg/modules/entities/npcs"><img src="https://img.shields.io/badge/Read%20the%20Docs-docs.saki.gg-blue?style=for-the-badge&logo=gitbook&logoColor=white" alt="Read the Docs"></a>

</div>

## 🔨 Building from source

```bash
./gradlew build
```

The plugin jar will be in `build/libs/`.

---

<div align="center">

Licensed under the [MIT License](LICENSE) · Made by [SakiPowered](https://saki.gg)

</div>
