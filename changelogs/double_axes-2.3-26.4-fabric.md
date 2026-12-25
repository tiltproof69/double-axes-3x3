# Double Axes 3x3! 2.3 - Minecraft 26.4 and 26.4.1 (Fabric)

First version for Minecraft 26.4 and 26.4.1 on Fabric.

The biggest update so far. If you come from 1.5.2, this is what's different:

**New**
- **21 versions** in one go: Minecraft 1.12.2 to 26.4.1, on Forge, NeoForge and Fabric.
- **Preview:** an outline shows every block your next swing takes. It's on from the start, right-click in the air to switch it off or on.
- **3x3 stripping:** right-click a log and the logs around it get stripped too. Sneak for just one.
- **Timber:** chop one log and the whole tree comes down, up to 128 logs. The leaves drop right away and a sapling gets planted. Your log walls stay.
- **Whirlwind:** right-click a mob up to 16 blocks away and the axe flies through everything on the way and back. With Radiance on the same axe it burns too. Your hand stays empty until it's back.
- **Tunneler** digs 2 or 3 deep, **Magnetism** brings drops and XP to you, **Molten Core** smelts what you break, **Radiance** lights up the area around you.
- **Copper double axes**, plain and Enhanced.
- **Settings** for the 3x3, Timber, Whirlwind, the saplings and the leaves, in `config/double_axes-common.toml`.
- **Block list:** put blocks in the tag `double_axes:blacklist` and the 3x3 leaves them alone.
- An advancement tab with five steps.
- **Teams up with Hammers, Spades and Spaxers 3x3!** (2.3 or newer): one tab, one Enhanced Stick for every recipe, one book per shared enchantment, one preview switch.

**Changed**
- A swing is as slow as the hardest block in it, so no more ripping out hard blocks by hitting a soft one.
- Most plain double axes chop a bit slower than before, but swing faster in a fight. The Enhanced Iron one chops a lot faster. Damage and durability are the same.
- Seismic Shift now goes together with Looting, Fire Aspect, Knockback, Smite and the others it used to refuse.

**Fixed**
- The 3x3 ignored claims and spawn protection for the blocks around the one you hit. Now it asks for every single block.
- Chests, barrels and other blocks that store things broke along when they were in the 3x3. Now they stay, unless you hit them yourself.
- The 3x3 sometimes went the wrong way when you turned while chopping. Now it always goes by the side you hit.
