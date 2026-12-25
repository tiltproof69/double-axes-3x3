package com.marvvinekk.doubleaxes.init;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Map;
import java.util.EnumMap;

import com.marvvinekk.doubleaxes.item.EnhancedStickItem;
import com.marvvinekk.doubleaxes.item.DoubleAxeTier;
import com.marvvinekk.doubleaxes.item.DoubleAxeItem;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class DoubleAxesItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, DoubleAxesMod.MODID);
	public static final Map<DoubleAxeTier, RegistryObject<Item>> DOUBLE_AXES = new EnumMap<>(DoubleAxeTier.class);
	public static final RegistryObject<Item> ENHANCED_STICK = REGISTRY.register("enhanced_stick", EnhancedStickItem::new);

	static {
		for (DoubleAxeTier tier : DoubleAxeTier.values())
			DOUBLE_AXES.put(tier, REGISTRY.register(tier.id(), () -> new DoubleAxeItem(tier)));
	}

	private DoubleAxesItems() {
	}
}
