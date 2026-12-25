package com.marvvinekk.doubleaxes.area;

import net.minecraftforge.common.util.Constants;

import net.minecraft.world.server.ServerWorld;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.fluid.Fluids;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.block.Blocks;
import net.minecraft.block.BlockState;

import com.marvvinekk.doubleaxes.init.DoubleAxesBlocks;

public final class Radiance {
	public static final int LIGHT = 14;
	static final int QUIET = Constants.BlockFlags.BLOCK_UPDATE | Constants.BlockFlags.UPDATE_NEIGHBORS;

	private Radiance() {
	}

	public static boolean hasIt(ItemStack stack) {
		return AxeArea.isDoubleAxe(stack) && AxeArea.level(stack, "radiance") > 0;
	}

	public static boolean isHolding(PlayerEntity player) {
		return !player.isSpectator() && (hasIt(player.getHeldItemMainhand()) || hasIt(player.getHeldItemOffhand()));
	}

	private static boolean needsLight(PlayerEntity player) {
		return !player.isSpectator() && (familyHasIt(player.getHeldItemMainhand()) || familyHasIt(player.getHeldItemOffhand()));
	}

	private static boolean familyHasIt(ItemStack stack) {
		return !stack.isEmpty() && stack.getItem().getRegistryName() != null && Family.isFamily(stack.getItem().getRegistryName().getNamespace()) && AxeArea.level(stack, "radiance") > 0;
	}

	public static void tick(ServerPlayerEntity player) {
		if (player.ticksExisted % 2 != 0 || !isHolding(player))
			return;
		ServerWorld world = player.getServerWorld();
		BlockPos head = new BlockPos(player.getEyePosition(1.0F));
		if (!place(world, head))
			place(world, head.down());
	}

	private static boolean place(ServerWorld world, BlockPos pos) {
		if (!world.isBlockLoaded(pos))
			return false;
		BlockState state = world.getBlockState(pos);
		if (Family.isLight(state))
			return true;
		if (state.isAir()) {
			world.setBlockState(pos, DoubleAxesBlocks.AXE_LIGHT.get().getDefaultState(), QUIET);
			return true;
		}
		if (state.isIn(Blocks.WATER) && state.getFluidState().isSource()) {
			world.setBlockState(pos, DoubleAxesBlocks.AXE_LIGHT.get().getDefaultState().with(AxeLightBlock.WATERLOGGED, true), QUIET);
			return true;
		}
		return false;
	}

	public static boolean wanted(World world, BlockPos pos) {
		for (PlayerEntity player : world.getPlayers()) {
			if (!needsLight(player) || player.getPosition().distanceSq(pos) > 9.0D)
				continue;
			BlockPos head = new BlockPos(player.getEyePosition(1.0F));
			if (head.equals(pos) || head.down().equals(pos))
				return true;
		}
		return false;
	}

	static BlockState emptied(BlockState light) {
		return light.get(AxeLightBlock.WATERLOGGED) ? Fluids.WATER.getStillFluidState(false).getBlockState() : Blocks.AIR.getDefaultState();
	}
}
