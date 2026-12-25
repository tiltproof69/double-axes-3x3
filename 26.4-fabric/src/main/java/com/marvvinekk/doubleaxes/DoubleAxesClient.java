package com.marvvinekk.doubleaxes;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.core.Registry;
import com.marvvinekk.doubleaxes.area.WhirlwindEntity;
import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ClientModInitializer;

import com.marvvinekk.doubleaxes.init.DoubleAxesEntities;
import com.marvvinekk.doubleaxes.area.WhirlwindRenderer;
import com.marvvinekk.doubleaxes.area.AreaPreview;

@Environment(EnvType.CLIENT)
public class DoubleAxesClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, Identifier.fromNamespaceAndPath("double_axes", "whirlwind"), (EntityRendererProvider<WhirlwindEntity>) WhirlwindRenderer::new);
		AreaPreview.init();
	}
}
