package com.marvvinekk.doubleaxes.area;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.common.config.Config;

import com.marvvinekk.doubleaxes.DoubleAxesMod;

@Config(modid = DoubleAxesMod.MODID, name = "double_axes-common")
public final class AxeConfig {
	@Config.Comment("The 3x3 area")
	public static final Area area = new Area();
	@Config.Comment("Timber")
	public static final Timber timber = new Timber();
	@Config.Comment("Whirlwind")
	public static final Whirlwind whirlwind = new Whirlwind();

	private AxeConfig() {
	}

	public static final class Area {
		@Config.Comment("Double axes chop a 3x3 (5x5 with Seismic Shift). Off = they work like normal axes.")
		public boolean enabled = true;
		@Config.Comment("Blocks the area never takes, by id (e.g. minecraft:bookshelf). The block you hit still breaks.")
		public String[] blacklist = {};
	}

	public static final class Timber {
		@Config.Comment("Timber fells whole natural trees.")
		public boolean enabled = true;
		@Config.Comment("Most logs one Timber swing can take.")
		@Config.RangeInt(min = 1, max = 1024)
		public int maxLogs = 128;
		@Config.Comment("After Timber fells a tree, a sapling of that tree is planted.")
		public boolean replant = true;
		@Config.Comment("After Timber fells a tree, its leaves fall at once instead of decaying slowly.")
		public boolean fastLeafDecay = true;
	}

	public static final class Whirlwind {
		@Config.Comment("Whirlwind throws the double axe at the mob you right-click.")
		public boolean enabled = true;
		@Config.Comment("Damage as a multiple of the axe's attack damage.")
		@Config.RangeDouble(min = 0.0D, max = 10.0D)
		public double damageMultiplier = 1.5D;
		@Config.Comment("Cooldown in ticks (20 = 1 second).")
		@Config.RangeInt(min = 0, max = 1200)
		public int cooldown = 60;
		@Config.Comment("Durability used per throw.")
		@Config.RangeInt(min = 0, max = 100)
		public int durability = 6;
	}

	@Mod.EventBusSubscriber(modid = DoubleAxesMod.MODID)
	public static final class Sync {
		private Sync() {
		}

		@SubscribeEvent
		public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
			if (DoubleAxesMod.MODID.equals(event.getModID()))
				ConfigManager.sync(DoubleAxesMod.MODID, Config.Type.INSTANCE);
		}
	}
}
