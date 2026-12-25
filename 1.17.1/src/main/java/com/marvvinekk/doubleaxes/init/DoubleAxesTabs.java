package com.marvvinekk.doubleaxes.init;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.network.chat.Component;

import com.marvvinekk.doubleaxes.item.DoubleAxeTier;
import com.marvvinekk.doubleaxes.area.Family;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class DoubleAxesTabs {
	public static CreativeModeTab TAB;

	private DoubleAxesTabs() {
	}

	public static void load() {
		if (Family.isLead())
			TAB = new CreativeModeTab(DoubleAxesMod.MODID + "." + DoubleAxesMod.MODID) {
				@Override
				public ItemStack makeIcon() {
					return new ItemStack(DoubleAxesItems.DOUBLE_AXES.get(DoubleAxeTier.ENHANCED_IRON).get());
				}

				@Override
				public Component getDisplayName() {
					return new TranslatableComponent(Family.together() ? "item_group.double_axes.family" : "item_group.double_axes.double_axes");
				}
			};
	}

	public static boolean shows(CreativeModeTab tab) {
		return tab == CreativeModeTab.TAB_TOOLS || tab == CreativeModeTab.TAB_SEARCH || tab.getRecipeFolderName().equals(Family.lead() + "." + Family.lead());
	}
}
