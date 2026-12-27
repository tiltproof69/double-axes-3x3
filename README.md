<p align="center"><img src="assets/banner.jpg" alt="Double Axes 3x3!" width="100%"></p>

<p align="center">
Double axes that chop a whole <b>3x3</b> with every swing, plus Timber and Whirlwind.<br>
<b>Forge</b> · <b>NeoForge</b> · <b>Fabric</b> &nbsp;|&nbsp; Minecraft 1.12.2 all the way up to 26.4.1
</p>

<p align="center">
<a href="https://www.curseforge.com/minecraft/mc-mods/double-axes-extension"><b>CurseForge</b></a> &nbsp;·&nbsp;
<a href="https://modrinth.com/mod/double-axes-3x3"><b>Modrinth</b></a> &nbsp;·&nbsp;
<a href="https://github.com/tiltproof69/double-axes-3x3/wiki"><b>Wiki</b></a> &nbsp;·&nbsp;
<a href="https://discord.gg/tP9PZvUNjW"><b>Discord</b></a> &nbsp;·&nbsp;
<a href="LICENSE"><b>MIT</b></a>
</p>

---

- **3x3 chopping** that lines up with whatever side you hit. Sneak for just one block.
- **3x3 stripping** with a right-click.
- **A preview** that shows what the next swing takes.
- **14 double axes**, from wood to netherite, each with an Enhanced version.
- **Timber** fells the whole tree and plants a new one, **Whirlwind** throws the axe. Plus Seismic Shift, Tunneler, Magnetism, Molten Core and Radiance.
- **Safe on servers**: claims, spawn protection and your own list of protected blocks count for every single block.

<p align="center"><img src="assets/lineup.jpg" alt="All 14 double axes" width="100%"></p>

## Found a bug? Got an idea?

**[Report a bug](../../issues/new?template=bug_report.yml)** or **[suggest something](../../issues/new?template=suggestion.yml)** - a crash log or `latest.log` helps a ton!
Give the [open issues](../../issues) a quick look first, and if it's already there, leave a 👍 on it.
Just have a question? The [wiki](https://github.com/tiltproof69/double-axes-3x3/wiki) has every recipe, enchantment and setting, and [Discord](https://discord.gg/tP9PZvUNjW) is the fastest way to reach me.

| Log | Where |
|---|---|
| **Crash** | `.minecraft/crash-reports/` - the newest file |
| **Anything else** | `.minecraft/logs/latest.log` |

Using a launcher like CurseForge, Prism or Modrinth App? Open your instance folder and the files are in the same place.
Big logs are easiest to share through [mclo.gs](https://mclo.gs).

## Versions

| Loader | Minecraft |
|---|---|
| **NeoForge** | 26.4.1 · 26.4 (both beta, NeoForge itself is still beta there) · 26.3 · 26.2 · 26.1.2 · 1.21.8 · 1.21.4 · 1.21.1 · 1.20.6 · 1.20.4 |
| **Fabric** | 26.4.1 · 26.4 · 26.3 · 26.1.2 · 1.21.8 · 1.20.1 · 1.19.2 (needs Fabric API) |
| **Forge** | 1.20.1 · 1.19.4 · 1.19.2 · 1.18.2 · 1.17.1 · 1.16.5 · 1.12.2 |

The jars are on [CurseForge](https://www.curseforge.com/minecraft/mc-mods/double-axes-extension/files) and [Modrinth](https://modrinth.com/mod/double-axes-3x3/versions), not here.

## The 3x3 family

Double Axes 3x3! works on its own and teams up with [Hammers 3x3!](https://github.com/tiltproof69/hammers-3x3), [Spades 3x3!](https://github.com/tiltproof69/spades-3x3) and [Spaxers 3x3!](https://github.com/tiltproof69/spaxers-3x3): one Enhanced Stick for every recipe, one book per shared
enchantment, one preview switch and one list of protected blocks for all of them (1.16.5 and newer).

## Building it yourself

Every version is its own Gradle project in its own folder, so go into the folder, not the root:

```
cd 1.21.1
./gradlew build
```

The jar ends up in `build/libs/`. To look at it in IntelliJ, open the version's folder. `runClient` and `runServer` start the game.

- **Java for Gradle:** 25 for `1.20.1-forge` and 26.x, 17 for `1.12.2` and `1.19.2-fabric`, 21 for the rest. The Java that Minecraft needs gets downloaded by itself,
  except for `1.12.2`, that one wants Java 8 installed too.
- **1.12.2, first time only:** run `./gradlew --init-script mcsources.gradle fetchMcSources` before starting the game.

What's where, the same in every folder:

| | |
|---|---|
| `area/` | the 3x3 itself, its preview, the settings and the enchantment powers |
| `item/` · `init/` | the tools and where they get registered |
| `enchantment/` | the enchantments, up to 1.20.6. After that they're data files |
| `src/main/resources` | textures, recipes, tags, texts |

## Modpacks

Yes, in any modpack, on any platform, without asking. It's [MIT](LICENSE).

---

<p align="center">
Made by <b>Marvvinekk</b> · <a href="https://www.curseforge.com/members/marvvinekk/projects">More of my mods</a> · <a href="https://ko-fi.com/marvvinekk">Ko-fi</a>
</p>
