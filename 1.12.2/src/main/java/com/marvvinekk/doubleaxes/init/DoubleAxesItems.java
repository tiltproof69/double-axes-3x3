package com.marvvinekk.doubleaxes.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.event.RegistryEvent;

import net.minecraft.item.Item;

import java.util.Map;
import java.util.EnumMap;

import com.marvvinekk.doubleaxes.item.EnhancedStickItem;
import com.marvvinekk.doubleaxes.item.DoubleAxeTier;
import com.marvvinekk.doubleaxes.item.DoubleAxeItem;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

@Mod.EventBusSubscriber(modid = DoubleAxesMod.MODID)
public final class DoubleAxesItems {
	public static final Map<DoubleAxeTier, Item> DOUBLE_AXES = new EnumMap<>(DoubleAxeTier.class);
	public static Item ENHANCED_STICK;

	private DoubleAxesItems() {
	}

	@SubscribeEvent
	public static void registerItems(RegistryEvent.Register<Item> event) {
		DoubleAxesTabs.load();
		ENHANCED_STICK = new EnhancedStickItem();
		event.getRegistry().register(ENHANCED_STICK);
		for (DoubleAxeTier tier : DoubleAxeTier.values()) {
			Item axe = new DoubleAxeItem(tier);
			DOUBLE_AXES.put(tier, axe);
			event.getRegistry().register(axe);
		}
	}
}
