# WahsarStats

A Spigot 1.16.5 plugin to give items custom stats, made for the WahsarCraft server. Hold an item, type a command, and it gets its own damage, critical hits, durability or potion effects.

SoraxDubbing wrote most of it, and I helped.

## Commands

Everything starts with `/WahsarStats` and applies to the item in your hand.

| Command | What it changes |
|---|---|
| `stats damage set`, `min`, `max`, `reset` | Fixed damage, or a random value between two limits |
| `stats critic chance`, `damage`, `reset` | Chance and strength of critical hits |
| `stats durability max`, `actual`, `repaire` | Custom durability |
| `stats defense set`, `add`, `remove`, `reset` | Defense |
| `potion add`, `remove` | Effect given while the item is held |
| `enchant add`, `remove` | Enchantments |
| `attribute add`, `remove` | Minecraft attributes |
| `custom name`, `lore`, `glow` | Name, description and glow |

When an item runs out of custom durability, it stays in the player's hand but can't hit anything until it's repaired.

The stats are stored in the item itself (NBT). The plugin also fires its own events, such as `ItemBrokeEvent` and `ItemCriticGiveDamageEvent`, so other plugins can react to them.

## Build

You need a JDK 16 or later and Maven.

```bash
mvn clean package
```

Then copy the jar from `target/` to the server's `plugins` folder. It uses [NBT API](https://github.com/tr7zw/Item-NBT-API) to store the stats.
