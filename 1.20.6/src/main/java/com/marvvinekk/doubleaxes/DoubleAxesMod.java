package com.marvvinekk.doubleaxes;

import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.bus.api.IEventBus;

import com.marvvinekk.doubleaxes.init.DoubleAxesTabs;
import com.marvvinekk.doubleaxes.init.DoubleAxesEnchantments;
import com.marvvinekk.doubleaxes.init.DoubleAxesItems;
import com.marvvinekk.doubleaxes.init.DoubleAxesEntities;
import com.marvvinekk.doubleaxes.init.DoubleAxesBlocks;
import com.marvvinekk.doubleaxes.area.Family;
import com.marvvinekk.doubleaxes.area.AxeConfig;

@Mod(DoubleAxesMod.MODID)
public class DoubleAxesMod {
	public static final String MODID = "double_axes";

	public DoubleAxesMod(IEventBus modEventBus, ModContainer container) {
		DoubleAxesItems.REGISTRY.register(modEventBus);
		DoubleAxesBlocks.REGISTRY.register(modEventBus);
		DoubleAxesEntities.REGISTRY.register(modEventBus);
		DoubleAxesTabs.REGISTRY.register(modEventBus);
		DoubleAxesEnchantments.REGISTRY.register(modEventBus);
		modEventBus.addListener(Family::addPacks);
		container.registerConfig(ModConfig.Type.COMMON, AxeConfig.SPEC, "double_axes-common.toml");
	}
}
