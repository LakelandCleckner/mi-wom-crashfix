# MI x Weapons of Miracles Crash Fix

A tiny fix for a crash between Modern Industrialization and Weapons of Miracles.

## The problem

Weapons of Miracles asks the item in your hand for the level of one of its enchantments. The drills and chainsaws of Modern Industrialization and Extended Industrialization look that up through the enchantment's registry. When the enchantment isn't tied to one, the lookup is empty and the game crashes.

## The fix

The tools now answer "level 0" in that case. Nothing else changes: real enchantments and the tools' own built-in ones work as before.

It covers the steam drill, the diesel tools, and Extended Industrialization's electric tools and steam chainsaw.

## Requirements

| | |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1 or newer 21.1.x |
| Where | **server and client** |

Made for Modern Industrialization, with or without Extended Industrialization, together with Weapons of Miracles. If a mod is missing, the fix does nothing.

## Building

You need Java 21 and an internet connection.

```
./gradlew build
```

On Windows use `gradlew.bat build`. The jar ends up in `build/libs/mi_wom_crashfix-1.0.0.jar`.

## Credits

Made by [LakelandCleckner](https://github.com/LakelandCleckner).

This is an unofficial fix. The mods it is for:

- [Modern Industrialization](https://modrinth.com/mod/modern-industrialization) by Azercoco and Technici4n
- [Extended Industrialization](https://modrinth.com/mod/extended-industrialization) by Swedz
- [Weapons of Miracles](https://modrinth.com/mod/weapons-of-miracles) by reascer
- [NeoForge](https://neoforged.net) by the NeoForged team

All of them belong to their authors. None of their code or files is included here, and this project is not affiliated with or endorsed by them.

## License

[MIT](LICENSE)
