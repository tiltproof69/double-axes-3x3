package com.marvvinekk.doubleaxes;

import net.fabricmc.api.ModInitializer;

import com.marvvinekk.doubleaxes.init.DoubleAxesTabs;
import com.marvvinekk.doubleaxes.init.DoubleAxesItems;
import com.marvvinekk.doubleaxes.init.DoubleAxesEntities;
import com.marvvinekk.doubleaxes.init.DoubleAxesEnchantments;
import com.marvvinekk.doubleaxes.init.DoubleAxesBlocks;
import com.marvvinekk.doubleaxes.area.Family;
import com.marvvinekk.doubleaxes.area.AxeEvents;
import com.marvvinekk.doubleaxes.area.AxeConfig;

public class DoubleAxesMod implements ModInitializer {
	public static final String MODID = "double_axes";

	@Override
	public void onInitialize() {
		AxeConfig.load();
		DoubleAxesItems.register();
		DoubleAxesBlocks.register();
		DoubleAxesEntities.register();
		DoubleAxesTabs.register();
		DoubleAxesEnchantments.register();
		Family.addPacks();
		AxeEvents.init();
	}
}
