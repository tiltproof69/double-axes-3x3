package com.marvvinekk.doubleaxes.area;

import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.player.PlayerRenderer;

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
	public static void onRegisterStateModifiers(RegisterRenderStateModifiersEvent event) {
		event.registerEntityModifier(PlayerRenderer.class, EmptyHand::onExtract);
	}
}
