package com.marvvinekk.doubleaxes.area;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.item.Item;
import net.minecraft.client.resources.model.ModelResourceLocation;

import com.marvvinekk.doubleaxes.init.DoubleAxesItems;
import com.marvvinekk.doubleaxes.init.DoubleAxesEntities;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

@Mod.EventBusSubscriber(modid = DoubleAxesMod.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class AxeClientSetup {
	private AxeClientSetup() {
	}

	@SubscribeEvent
	public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(DoubleAxesEntities.WHIRLWIND.get(), WhirlwindRenderer::new);
	}

	@SubscribeEvent
	public static void onModifyModels(ModelEvent.ModifyBakingResult event) {
		for (RegistryObject<Item> axe : DoubleAxesItems.DOUBLE_AXES.values())
			event.getModels().computeIfPresent(new ModelResourceLocation(axe.getId(), "inventory"), (id, model) -> EmptyHand.wrap(model));
	}
}
