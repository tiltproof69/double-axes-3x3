package com.marvvinekk.doubleaxes.area;

import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;
import net.neoforged.neoforge.client.renderstate.AvatarRenderStateModifier;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.entity.Avatar;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.entity.ClientAvatarEntity;

import com.marvvinekk.doubleaxes.init.DoubleAxesEntities;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

@EventBusSubscriber(modid = DoubleAxesMod.MODID, value = Dist.CLIENT)
public final class AxeClientSetup {
	private AxeClientSetup() {
	}

	@SubscribeEvent
	public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(DoubleAxesEntities.WHIRLWIND.get(), WhirlwindRenderer::new);
	}

	@SubscribeEvent
	public static void onRegisterStateModifiers(RegisterRenderStateModifiersEvent event) {
		event.registerAvatarEntityModifier(new AvatarRenderStateModifier() {
			@Override
			public <T extends Avatar & ClientAvatarEntity> void accept(T avatar, AvatarRenderState state) {
				EmptyHand.onExtract(avatar, state);
			}
		});
	}
}
