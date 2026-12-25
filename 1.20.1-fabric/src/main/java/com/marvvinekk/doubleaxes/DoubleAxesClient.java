package com.marvvinekk.doubleaxes;

import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ClientModInitializer;

import com.marvvinekk.doubleaxes.init.DoubleAxesEntities;
import com.marvvinekk.doubleaxes.area.WhirlwindRenderer;
import com.marvvinekk.doubleaxes.area.AreaPreviewClient;

@Environment(EnvType.CLIENT)
public class DoubleAxesClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.register(DoubleAxesEntities.WHIRLWIND.get(), WhirlwindRenderer::new);
		AreaPreviewClient.init();
	}
}
