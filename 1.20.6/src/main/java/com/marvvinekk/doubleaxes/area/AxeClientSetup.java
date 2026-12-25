package com.marvvinekk.doubleaxes.area;

import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.item.Item;
import net.minecraft.client.resources.model.ModelResourceLocation;

import com.marvvinekk.doubleaxes.init.DoubleAxesItems;
import com.marvvinekk.doubleaxes.init.DoubleAxesEntities;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

@EventBusSubscriber(modid = DoubleAxesMod.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class AxeClientSetup {
	private AxeClientSetup() {
	}

	@SubscribeEvent
	public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(DoubleAxesEntities.WHIRLWIND.get(), WhirlwindRenderer::new);
	}

	@SubscribeEvent
	public static void onModifyModels(ModelEvent.ModifyBakingResult event) {
		for (DeferredItem<Item> axe : DoubleAxesItems.DOUBLE_AXES.values())
			event.getModels().computeIfPresent(new ModelResourceLocation(axe.getId(), "inventory"), (id, model) -> EmptyHand.wrap(model));
	}
}
