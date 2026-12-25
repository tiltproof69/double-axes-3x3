package com.marvvinekk.doubleaxes.init;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;

import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

import com.marvvinekk.doubleaxes.item.DoubleAxeTier;
import com.marvvinekk.doubleaxes.area.Family;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class DoubleAxesTabs {
	public static CreativeTabs TAB;

	private DoubleAxesTabs() {
	}

	public static void load() {
		if (TAB == null && Family.isLead())
			TAB = new CreativeTabs(Family.tabLabel(DoubleAxesMod.MODID)) {
				@Override
				@SideOnly(Side.CLIENT)
				public ItemStack getTabIconItem() {
					return new ItemStack(DoubleAxesItems.DOUBLE_AXES.get(DoubleAxeTier.ENHANCED_IRON));
				}

				@Override
				@SideOnly(Side.CLIENT)
				public String getTranslatedTabLabel() {
					return Family.together() ? "item_group.double_axes.family" : super.getTranslatedTabLabel();
				}
			};
	}

	public static boolean shows(CreativeTabs tab) {
		return tab == CreativeTabs.TOOLS || tab == CreativeTabs.SEARCH || tab.getTabLabel().equals(Family.tabLabel(Family.lead()));
	}
}
