package com.marvvinekk.doubleaxes.init;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.resources.ResourceLocation;

import net.fabricmc.fabric.api.client.itemgroup.FabricItemGroupBuilder;

import com.marvvinekk.doubleaxes.item.DoubleAxeTier;
import com.marvvinekk.doubleaxes.area.Family;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class DoubleAxesTabs {
	public static CreativeModeTab TAB;

	private DoubleAxesTabs() {
	}

	public static void register() {
		if (Family.isLead())
			TAB = FabricItemGroupBuilder.build(new ResourceLocation(DoubleAxesMod.MODID, Family.together() ? "family" : DoubleAxesMod.MODID), () -> new ItemStack(DoubleAxesItems.DOUBLE_AXES.get(DoubleAxeTier.ENHANCED_IRON).get()));
	}

	public static boolean shows(CreativeModeTab tab) {
		String name = tab.getRecipeFolderName();
		return tab == CreativeModeTab.TAB_TOOLS || tab == CreativeModeTab.TAB_SEARCH || name.equals(Family.lead() + "." + Family.lead()) || name.equals(Family.lead() + ".family");
	}
}
