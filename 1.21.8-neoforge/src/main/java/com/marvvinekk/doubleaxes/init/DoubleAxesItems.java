package com.marvvinekk.doubleaxes.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import java.util.Map;
import java.util.EnumMap;

import com.marvvinekk.doubleaxes.item.EnhancedStickItem;
import com.marvvinekk.doubleaxes.item.DoubleAxeTier;
import com.marvvinekk.doubleaxes.item.DoubleAxeItem;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class DoubleAxesItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(DoubleAxesMod.MODID);
	public static final Map<DoubleAxeTier, DeferredItem<Item>> DOUBLE_AXES = new EnumMap<>(DoubleAxeTier.class);
	public static final DeferredItem<Item> ENHANCED_STICK = REGISTRY.registerItem("enhanced_stick", EnhancedStickItem::new);

	static {
		for (DoubleAxeTier tier : DoubleAxeTier.values())
			DOUBLE_AXES.put(tier, REGISTRY.registerItem(tier.id(), properties -> new DoubleAxeItem(tier, properties)));
	}

	private DoubleAxesItems() {
	}
}
