# VillagerLeash

Villager transport without a boat. Leash villagers, animals and hostile mobs with an ordinary lead — no commands, no setup.

[![SpigotMC](https://img.shields.io/badge/SpigotMC-Download-orange)](https://www.spigotmc.org/resources/villagerleash.99410/)

## Features

- **Any living mob** — villagers, animals, monsters, all of it
- **Works out of the box** — no commands and no config needed
- **Main or off hand** — hold the lead in either one
- **Release with a right-click** — and the lead drops back
- **Free in creative** — leads aren't consumed in creative mode
- **Whitelist and blacklist** — allow or block specific mob types
- **Permissions** — `leash.use`, enabled for everyone by default
- **No dependencies** — one small jar

## Usage

Hold a lead and right-click a mob to leash it. Right-click it again to release it.

Great for moving villagers between trading halls, transporting livestock, stocking zoos and adventure maps, or just taking a zombie for a walk.

## Installation

1. Download the latest version from [SpigotMC](https://www.spigotmc.org/resources/villagerleash.99410/).
2. Drop the jar into your server's `plugins` folder.
3. Restart the server.

Requires Minecraft **1.15 or newer** on Spigot or Paper.

## Configuration

The config is generated at `plugins/Villagerleash/config.yml` on first start:

```yaml
useWhiteList: false
useBlackList: false
whiteList:
  - VILLAGER
blackList:
  - CREEPER
```

Both lists are disabled by default, so every living mob can be leashed.

| `useWhiteList` | `useBlackList` | Result |
| --- | --- | --- |
| `false` | `false` | Every living mob can be leashed |
| `true` | `false` | Only mobs on `whiteList` |
| `false` | `true` | Every mob except those on `blackList` |
| `true` | `true` | Only mobs on `whiteList` that are not on `blackList` |

Use Bukkit entity names such as `VILLAGER`, `COW`, `ZOMBIE` or `CREEPER`.

## Permissions

| Permission | Description | Default |
| --- | --- | --- |
| `leash.use` | Allows leashing mobs | `true` |

## Building

```bash
mvn package
```

The jar is written to `target/`.

## Links

- [SpigotMC](https://www.spigotmc.org/resources/villagerleash.99410/)
- [the-codeboy.com](https://the-codeboy.com)
- [Issues](https://github.com/the-codeboys/villagerleash/issues)
