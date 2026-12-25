package com.marvvinekk.doubleaxes.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.CreativeModeTabEvent;
import net.minecraftforge.common.CreativeModeTabRegistry;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;

import com.marvvinekk.doubleaxes.item.DoubleAxeTier;
import com.marvvinekk.doubleaxes.area.Family;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

@Mod.EventBusSubscriber(modid = DoubleAxesMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class DoubleAxesTabs {
	private DoubleAxesTabs() {
	}

	@SubscribeEvent
	public static void register(CreativeModeTabEvent.Register event) {
		if (Family.isLead())
			event.registerCreativeModeTab(new ResourceLocation(DoubleAxesMod.MODID, DoubleAxesMod.MODID), builder -> builder
					.title(Component.translatable(Family.together() ? "item_group.double_axes.family" : "item_group.double_axes.double_axes"))
					.icon(() -> new ItemStack(DoubleAxesItems.DOUBLE_AXES.get(DoubleAxeTier.ENHANCED_IRON).get()))
					.displayItems((parameters, output) -> {
						for (DoubleAxeTier tier : DoubleAxeTier.values()) {
							if (tier == DoubleAxeTier.ENHANCED_WOODEN && !Family.stickFollows())
								output.accept(DoubleAxesItems.ENHANCED_STICK.get());
							output.accept(DoubleAxesItems.DOUBLE_AXES.get(tier).get());
						}
					}));
	}

	@SubscribeEvent
	public static void buildContents(CreativeModeTabEvent.BuildContents event) {
		ResourceLocation lead = new ResourceLocation(Family.lead(), Family.lead());
		if (event.getTab() == CreativeModeTabs.TOOLS_AND_UTILITIES || (!Family.isLead() && lead.equals(CreativeModeTabRegistry.getName(event.getTab()))))
			for (DoubleAxeTier tier : DoubleAxeTier.values())
				event.accept(DoubleAxesItems.DOUBLE_AXES.get(tier).get());
	}
}
