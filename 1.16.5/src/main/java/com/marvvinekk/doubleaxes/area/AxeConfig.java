package com.marvvinekk.doubleaxes.area;

import net.minecraftforge.common.ForgeConfigSpec;

public final class AxeConfig {
	public static final ForgeConfigSpec SPEC;
	public static final ForgeConfigSpec.BooleanValue AREA;
	public static final ForgeConfigSpec.BooleanValue TIMBER;
	public static final ForgeConfigSpec.IntValue TIMBER_LIMIT;
	public static final ForgeConfigSpec.BooleanValue TIMBER_REPLANT;
	public static final ForgeConfigSpec.BooleanValue TIMBER_FAST_LEAVES;
	public static final ForgeConfigSpec.BooleanValue WHIRLWIND;
	public static final ForgeConfigSpec.DoubleValue WHIRLWIND_DAMAGE;
	public static final ForgeConfigSpec.IntValue WHIRLWIND_COOLDOWN;
	public static final ForgeConfigSpec.IntValue WHIRLWIND_COST;

	static {
		ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
		builder.push("area");
		AREA = builder.comment("Double axes chop a 3x3 (5x5 with Seismic Shift). Off = they work like normal axes.").define("enabled", true);
		builder.pop().push("timber");
		TIMBER = builder.comment("Timber fells whole natural trees.").define("enabled", true);
		TIMBER_LIMIT = builder.comment("Most logs one Timber swing can take.").defineInRange("maxLogs", 128, 1, 1024);
		TIMBER_REPLANT = builder.comment("After Timber fells a tree, a sapling of that tree is planted.").define("replant", true);
		TIMBER_FAST_LEAVES = builder.comment("After Timber fells a tree, its leaves fall at once instead of decaying slowly.").define("fastLeafDecay", true);
		builder.pop().push("whirlwind");
		WHIRLWIND = builder.comment("Whirlwind throws the double axe at the mob you right-click.").define("enabled", true);
		WHIRLWIND_DAMAGE = builder.comment("Damage as a multiple of the axe's attack damage.").defineInRange("damageMultiplier", 1.5D, 0.0D, 10.0D);
		WHIRLWIND_COOLDOWN = builder.comment("Cooldown in ticks (20 = 1 second).").defineInRange("cooldown", 60, 0, 1200);
		WHIRLWIND_COST = builder.comment("Durability used per throw.").defineInRange("durability", 6, 0, 100);
		builder.pop();
		SPEC = builder.build();
	}

	private AxeConfig() {
	}
}
