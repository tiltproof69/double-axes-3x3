package com.marvvinekk.doubleaxes.init;

import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemGroup;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.util.text.ITextComponent;

import com.marvvinekk.doubleaxes.item.DoubleAxeTier;
import com.marvvinekk.doubleaxes.area.Family;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class DoubleAxesTabs {
	public static ItemGroup TAB;

	private DoubleAxesTabs() {
	}

	public static void load() {
		if (Family.isLead())
			TAB = new ItemGroup(DoubleAxesMod.MODID + "." + DoubleAxesMod.MODID) {
				@Override
				public ItemStack createIcon() {
					return new ItemStack(DoubleAxesItems.DOUBLE_AXES.get(DoubleAxeTier.ENHANCED_IRON).get());
				}

				@Override
				public ITextComponent getGroupName() {
					return new TranslationTextComponent(Family.together() ? "item_group.double_axes.family" : "item_group.double_axes.double_axes");
				}
			};
	}

	public static boolean shows(ItemGroup tab) {
		return tab == ItemGroup.TOOLS || tab == ItemGroup.SEARCH || tab.getPath().equals(Family.lead() + "." + Family.lead());
	}
}
