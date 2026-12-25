package com.marvvinekk.doubleaxes.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import com.marvvinekk.doubleaxes.item.DoubleAxeTier;
import com.marvvinekk.doubleaxes.area.Family;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

@EventBusSubscriber(modid = DoubleAxesMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public final class DoubleAxesTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DoubleAxesMod.MODID);

	static {
		if (Family.isLead())
			REGISTRY.register(DoubleAxesMod.MODID, () -> CreativeModeTab.builder()
					.title(Component.translatable(Family.together() ? "item_group.double_axes.family" : "item_group.double_axes.double_axes"))
					.icon(() -> new ItemStack(DoubleAxesItems.DOUBLE_AXES.get(DoubleAxeTier.ENHANCED_IRON).get()))
					.displayItems((parameters, output) -> {
						for (DoubleAxeTier tier : DoubleAxeTier.values()) {
							if (tier == DoubleAxeTier.ENHANCED_WOODEN && !Family.stickFollows())
								output.accept(DoubleAxesItems.ENHANCED_STICK.get());
							output.accept(DoubleAxesItems.DOUBLE_AXES.get(tier).get());
						}
					}).build());
	}

	private DoubleAxesTabs() {
	}

	@SubscribeEvent
	public static void buildContents(BuildCreativeModeTabContentsEvent event) {
		ResourceKey<CreativeModeTab> lead = ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(Family.lead(), Family.lead()));
		if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES || (!Family.isLead() && event.getTabKey().equals(lead)))
			for (DoubleAxeTier tier : DoubleAxeTier.values())
				event.accept(DoubleAxesItems.DOUBLE_AXES.get(tier).get());
	}
}
