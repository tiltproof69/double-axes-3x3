package com.marvvinekk.doubleaxes.area;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.event.ModelBakeEvent;

import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.model.IBakedModel;

import com.marvvinekk.doubleaxes.init.DoubleAxesItems;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

@Mod.EventBusSubscriber(modid = DoubleAxesMod.MODID, value = Side.CLIENT)
public final class AxeClientSetup {
	private AxeClientSetup() {
	}

	@SubscribeEvent
	public static void onModelRegistry(ModelRegistryEvent event) {
		model(DoubleAxesItems.ENHANCED_STICK);
		for (Item axe : DoubleAxesItems.DOUBLE_AXES.values())
			model(axe);
		RenderingRegistry.registerEntityRenderingHandler(WhirlwindEntity.class, WhirlwindRenderer::new);
	}

	@SubscribeEvent
	public static void onModifyModels(ModelBakeEvent event) {
		for (Item axe : DoubleAxesItems.DOUBLE_AXES.values()) {
			ModelResourceLocation id = new ModelResourceLocation(axe.getRegistryName(), "inventory");
			IBakedModel model = event.getModelRegistry().getObject(id);
			if (model != null)
				event.getModelRegistry().putObject(id, EmptyHand.wrap(model));
		}
	}

	private static void model(Item item) {
		ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
	}
}
