package com.marvvinekk.doubleaxes.init;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import com.marvvinekk.doubleaxes.item.DoubleAxeTier;
import com.marvvinekk.doubleaxes.area.Family;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class DoubleAxesTabs {
	private DoubleAxesTabs() {
	}

	public static void register() {
		if (Family.isLead())
			Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(DoubleAxesMod.MODID, DoubleAxesMod.MODID), FabricItemGroup.builder()
					.title(Component.translatable(Family.together() ? "item_group.double_axes.family" : "item_group.double_axes.double_axes"))
					.icon(() -> new ItemStack(DoubleAxesItems.DOUBLE_AXES.get(DoubleAxeTier.ENHANCED_IRON).get()))
					.displayItems((parameters, output) -> {
						for (DoubleAxeTier tier : DoubleAxeTier.values()) {
							if (tier == DoubleAxeTier.ENHANCED_WOODEN && !Family.stickFollows())
								output.accept(DoubleAxesItems.ENHANCED_STICK.get());
							output.accept(DoubleAxesItems.DOUBLE_AXES.get(tier).get());
						}
					}).build());
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
			for (DoubleAxeTier tier : DoubleAxeTier.values())
				entries.accept(DoubleAxesItems.DOUBLE_AXES.get(tier).get());
		});
		if (!Family.isLead())
			ItemGroupEvents.modifyEntriesEvent(ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(Family.lead(), Family.lead()))).register(entries -> {
				for (DoubleAxeTier tier : DoubleAxeTier.values())
					entries.accept(DoubleAxesItems.DOUBLE_AXES.get(tier).get());
			});
	}
}
