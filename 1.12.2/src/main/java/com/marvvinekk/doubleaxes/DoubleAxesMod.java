package com.marvvinekk.doubleaxes;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.Mod;

import net.minecraft.item.ItemStack;

import com.marvvinekk.doubleaxes.init.DoubleAxesItems;

@Mod(modid = DoubleAxesMod.MODID, name = "Double Axes 3x3!", version = DoubleAxesMod.VERSION, acceptedMinecraftVersions = "[1.12.2]")
public class DoubleAxesMod {
	public static final String MODID = "double_axes";
	public static final String VERSION = "2.3";

	@Mod.EventHandler
	public void init(FMLInitializationEvent event) {
		OreDictionary.registerOre("es", new ItemStack(DoubleAxesItems.ENHANCED_STICK, 1, OreDictionary.WILDCARD_VALUE));
	}
}
