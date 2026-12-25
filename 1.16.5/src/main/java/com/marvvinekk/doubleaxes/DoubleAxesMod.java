package com.marvvinekk.doubleaxes;

import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.eventbus.api.IEventBus;

import com.marvvinekk.doubleaxes.area.AxeArea;
import com.marvvinekk.doubleaxes.init.DoubleAxesTabs;
import com.marvvinekk.doubleaxes.init.DoubleAxesEnchantments;
import com.marvvinekk.doubleaxes.init.DoubleAxesItems;
import com.marvvinekk.doubleaxes.init.DoubleAxesEntities;
import com.marvvinekk.doubleaxes.init.DoubleAxesBlocks;
import com.marvvinekk.doubleaxes.area.AxeConfig;

@Mod(DoubleAxesMod.MODID)
public class DoubleAxesMod {
	public static final String MODID = "double_axes";

	public DoubleAxesMod() {
		IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
		AxeArea.init();
		DoubleAxesTabs.load();
		DoubleAxesItems.REGISTRY.register(modEventBus);
		DoubleAxesBlocks.REGISTRY.register(modEventBus);
		DoubleAxesEntities.REGISTRY.register(modEventBus);
		DoubleAxesEnchantments.REGISTRY.register(modEventBus);
		ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, AxeConfig.SPEC, "double_axes-common.toml");
	}
}
