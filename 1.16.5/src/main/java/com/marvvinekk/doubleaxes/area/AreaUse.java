package com.marvvinekk.doubleaxes.area;

import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.common.ForgeHooks;

import net.minecraft.world.World;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.Hand;
import net.minecraft.util.Direction;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.ServerPlayerEntity;

public final class AreaUse {
	private AreaUse() {
	}

	public static boolean allowed(ServerPlayerEntity player, World level, Hand hand, BlockPos pos, Direction face, ItemStack tool) {
		if (AxeArea.isProtected(level.getBlockState(pos)) || !level.isBlockModifiable(player, pos) || !player.canPlayerEdit(pos.offset(face), face, tool))
			return false;
		Vector3d middle = Vector3d.copyCentered(pos).add(face.getXOffset() * 0.5D, face.getYOffset() * 0.5D, face.getZOffset() * 0.5D);
		PlayerInteractEvent.RightClickBlock event = ForgeHooks.onRightClickBlock(player, hand, pos, new BlockRayTraceResult(middle, face, pos, false));
		return !event.isCanceled() && event.getUseItem() != Event.Result.DENY;
	}
}
