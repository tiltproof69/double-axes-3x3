package com.marvvinekk.doubleaxes.area;

public final class AxeConfig {
	private static final ConfigFile FILE = new ConfigFile("double_axes-common.toml");
	public static final ConfigFile.Bool AREA = FILE.define("area", "enabled", true, "Double axes chop a 3x3 (5x5 with Seismic Shift). Off = they work like normal axes.");
	public static final ConfigFile.Bool TIMBER = FILE.define("timber", "enabled", true, "Timber fells whole natural trees.");
	public static final ConfigFile.Int TIMBER_LIMIT = FILE.defineInRange("timber", "maxLogs", 128, 1, 1024, "Most logs one Timber swing can take.");
	public static final ConfigFile.Bool TIMBER_REPLANT = FILE.define("timber", "replant", true, "After Timber fells a tree, a sapling of that tree is planted.");
	public static final ConfigFile.Bool TIMBER_FAST_LEAVES = FILE.define("timber", "fastLeafDecay", true, "After Timber fells a tree, its leaves fall at once instead of decaying slowly.");
	public static final ConfigFile.Bool WHIRLWIND = FILE.define("whirlwind", "enabled", true, "Whirlwind throws the double axe at the mob you right-click.");
	public static final ConfigFile.Dbl WHIRLWIND_DAMAGE = FILE.defineInRange("whirlwind", "damageMultiplier", 1.5D, 0.0D, 10.0D, "Damage as a multiple of the axe's attack damage.");
	public static final ConfigFile.Int WHIRLWIND_COOLDOWN = FILE.defineInRange("whirlwind", "cooldown", 60, 0, 1200, "Cooldown in ticks (20 = 1 second).");
	public static final ConfigFile.Int WHIRLWIND_COST = FILE.defineInRange("whirlwind", "durability", 6, 0, 100, "Durability used per throw.");

	private AxeConfig() {
	}

	public static void load() {
		FILE.load();
	}
}
