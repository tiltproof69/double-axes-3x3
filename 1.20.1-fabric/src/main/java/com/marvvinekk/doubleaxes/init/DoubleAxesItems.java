package com.marvvinekk.doubleaxes.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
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
	public static final Supplier<Item> ENHANCED_STICK = register(BuiltInRegistries.ITEM, "enhanced_stick", EnhancedStickItem::new);

	static {
		for (DoubleAxeTier tier : DoubleAxeTier.values())
			DOUBLE_AXES.put(tier, register(BuiltInRegistries.ITEM, tier.id(), () -> new DoubleAxeItem(tier)));
	}

	private DoubleAxesItems() {
	}

	public static void register() {
	}

	private static <V, T extends V> Supplier<T> register(Registry<V> registry, String name, Supplier<T> factory) {
		T value = Registry.register(registry, new ResourceLocation(DoubleAxesMod.MODID, name), factory.get());
		return () -> value;
	}
}
