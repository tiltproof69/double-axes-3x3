package com.marvvinekk.doubleaxes.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import java.util.function.Supplier;

import net.minecraft.world.level.block.Block;

import com.marvvinekk.doubleaxes.area.AxeLightBlock;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class DoubleAxesBlocks {
	public static final Supplier<Block> AXE_LIGHT = register(BuiltInRegistries.BLOCK, "axe_light", AxeLightBlock::new);

	private DoubleAxesBlocks() {
	}

	public static void register() {
	}

	private static <V, T extends V> Supplier<T> register(Registry<V> registry, String name, Supplier<T> factory) {
		T value = Registry.register(registry, ResourceLocation.fromNamespaceAndPath(DoubleAxesMod.MODID, name), factory.get());
		return () -> value;
	}
}
