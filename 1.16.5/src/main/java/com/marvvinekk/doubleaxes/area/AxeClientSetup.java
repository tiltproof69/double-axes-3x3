package com.marvvinekk.doubleaxes.area;

import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.item.Item;
import net.minecraft.client.renderer.model.ModelResourceLocation;

import com.marvvinekk.doubleaxes.init.DoubleAxesItems;
import com.marvvinekk.doubleaxes.init.DoubleAxesEntities;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

@Mod.EventBusSubscriber(modid = DoubleAxesMod.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class AxeClientSetup {
	private AxeClientSetup() {
	}

	@SubscribeEvent
	public static void onClientSetup(FMLClientSetupEvent event) {
		RenderingRegistry.registerEntityRenderingHandler(DoubleAxesEntities.WHIRLWIND.get(), WhirlwindRenderer::new);
	}

	@SubscribeEvent
	public static void onModifyModels(ModelBakeEvent event) {
		for (RegistryObject<Item> axe : DoubleAxesItems.DOUBLE_AXES.values())
			event.getModelRegistry().computeIfPresent(new ModelResourceLocation(axe.getId(), "inventory"), (id, model) -> EmptyHand.wrap(model));
	}
}
