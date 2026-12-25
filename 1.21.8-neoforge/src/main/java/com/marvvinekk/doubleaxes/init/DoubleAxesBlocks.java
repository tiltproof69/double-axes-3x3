package com.marvvinekk.doubleaxes.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.Registries;

import com.marvvinekk.doubleaxes.area.AxeLightBlock;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class DoubleAxesBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(Registries.BLOCK, DoubleAxesMod.MODID);
	public static final DeferredHolder<Block, Block> AXE_LIGHT = REGISTRY.register("axe_light", AxeLightBlock::new);

	private DoubleAxesBlocks() {
	}
}
