package com.marvvinekk.doubleaxes.area;

import net.neoforged.neoforge.event.level.block.BreakBlockEvent;
import net.neoforged.neoforge.common.CommonHooks;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.GameMasterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.GameType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.core.BlockPos;

import java.util.Set;

public final class AxeBreaking {
	private AxeBreaking() {
	}

	public static void afterMine(Level world, BlockPos origin, LivingEntity entity, ItemStack tool) {
		if (!(world instanceof ServerLevel level) || !(entity instanceof ServerPlayer player) || tool.isEmpty())
			return;
		BlockState originState = level.getBlockState(origin);
		Set<BlockPos> area = Set.of();
		if (!player.isShiftKeyDown() && AxeArea.canStartArea(level, origin, originState)) {
			area = AxeArea.area(level, player, origin, originState, AxeArea.targetedFace(player, level, origin, originState), tool);
			if (AxeArea.hasTimber(tool))
				TimberCare.felled(level, player, origin, AxeArea.timberLogs(level, player, origin, originState), originState);
		}
		AxeDrops.afterBreak(level, player, tool, origin, area, level.getBlockEntity(origin) != null);
		GameType gameType = player.gameMode.getGameModeForPlayer();
		for (BlockPos pos : area) {
			BlockState state = level.getBlockState(pos);
			if (AxeArea.canSweep(level, player, pos, state) && level.mayInteract(player, pos))
				breakAsPlayer(level, player, gameType, pos, state, tool);
		}
	}

	private static void breakAsPlayer(ServerLevel level, ServerPlayer player, GameType gameType, BlockPos pos, BlockState state, ItemStack tool) {
		BreakBlockEvent event = CommonHooks.fireBlockBreak(level, gameType, player, pos, state);
		if (event.isCanceled())
			return;
		Block block = state.getBlock();
		if ((block instanceof GameMasterBlock && !player.canUseGameMasterBlocks()) || player.blockActionRestricted(level, pos, gameType))
			return;
		BlockEntity blockEntity = level.getBlockEntity(pos);
		if (player.connection != null)
			player.connection.send(new ClientboundLevelEventPacket(2001, pos, Block.getId(state), false));
		BlockState broken = block.playerWillDestroy(level, pos, state, player);
		boolean canHarvest = broken.canHarvestBlock(level, pos, player);
		ItemStack used = tool.copy();
		boolean removed = broken.onDestroyedByPlayer(level, pos, player, used, canHarvest, level.getFluidState(pos));
		if (removed)
			block.destroy(level, pos, broken);
		if (removed && canHarvest)
			block.playerDestroy(level, player, pos, broken, blockEntity, used);
	}
}
