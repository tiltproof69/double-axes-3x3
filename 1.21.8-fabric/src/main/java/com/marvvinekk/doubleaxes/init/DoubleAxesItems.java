package com.marvvinekk.doubleaxes.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import java.util.function.Function;
import java.util.function.Supplier;

import net.minecraft.world.item.Item;

import java.util.Map;
import java.util.EnumMap;

import com.marvvinekk.doubleaxes.item.EnhancedStickItem;
import com.marvvinekk.doubleaxes.item.DoubleAxeTier;
import com.marvvinekk.doubleaxes.item.DoubleAxeItem;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class DoubleAxesItems {
	public static final Map<DoubleAxeTier, Supplier<Item>> DOUBLE_AXES = new EnumMap<>(DoubleAxeTier.class);
	public static final Supplier<Item> ENHANCED_STICK = item("enhanced_stick", EnhancedStickItem::new);

	static {
		for (DoubleAxeTier tier : DoubleAxeTier.values())
			DOUBLE_AXES.put(tier, item(tier.id(), properties -> new DoubleAxeItem(tier, properties)));
	}

	private DoubleAxesItems() {
	}

	public static void register() {
	}

	private static Supplier<Item> item(String name, Function<Item.Properties, Item> factory) {
		Item item = Items.registerItem(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(DoubleAxesMod.MODID, name)), factory);
		return () -> item;
	}
}
