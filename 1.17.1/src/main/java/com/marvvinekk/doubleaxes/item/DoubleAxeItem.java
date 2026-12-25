package com.marvvinekk.doubleaxes.item;

import com.marvvinekk.doubleaxes.area.AreaUse;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ToolActions;
import net.minecraftforge.common.ToolAction;

import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionResult;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import java.util.List;

import com.marvvinekk.doubleaxes.init.DoubleAxesTabs;
import com.marvvinekk.doubleaxes.area.AxeConfig;
import com.marvvinekk.doubleaxes.area.AxeBreaking;
import com.marvvinekk.doubleaxes.area.AxeArea;

public class DoubleAxeItem extends AxeItem {
	public DoubleAxeItem(DoubleAxeTier tier) {
		super(tier.tier(), tier.attackDamage(), tier.attackSpeed(), tier.fireResistant() ? new Item.Properties().fireResistant() : new Item.Properties());
	}

	@Override
	protected boolean allowdedIn(CreativeModeTab tab) {
		return DoubleAxesTabs.shows(tab);
	}

	@Override
	public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity entity) {
		boolean result = super.mineBlock(stack, level, state, pos, entity);
		AxeBreaking.afterMine(level, pos, entity, stack);
		return result;
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		Level level = context.getLevel();
		BlockPos origin = context.getClickedPos();
		boolean strip = level.getBlockState(origin).getToolModifiedState(context.getLevel(), context.getClickedPos(), context.getPlayer(), context.getItemInHand(), ToolActions.AXE_STRIP) != null;
		InteractionResult result = super.useOn(context);
		if (strip && AxeConfig.AREA.get() && result.consumesAction() && !level.isClientSide() && context.getPlayer() instanceof ServerPlayer player && !player.isShiftKeyDown()) {
			for (BlockPos pos : AxeArea.plane(origin, context.getClickedFace(), AxeArea.radius(context.getItemInHand()))) {
				if (pos.equals(origin))
					continue;
				UseOnContext at = new UseOnContext(level, player, context.getHand(), context.getItemInHand(), new BlockHitResult(Vec3.atCenterOf(pos), context.getClickedFace(), pos, false));
				BlockState stripped = level.getBlockState(pos).getToolModifiedState(at.getLevel(), at.getClickedPos(), at.getPlayer(), at.getItemInHand(), ToolActions.AXE_STRIP);
				if (stripped != null && AreaUse.allowed(player, level, context.getHand(), pos, context.getClickedFace(), context.getItemInHand()))
					level.setBlock(pos, stripped, 11);
			}
		}
		return result;
	}

	public static boolean changes(UseOnContext context) {
		BlockState state = context.getLevel().getBlockState(context.getClickedPos());
		for (ToolAction action : List.of(ToolActions.AXE_STRIP, ToolActions.AXE_SCRAPE, ToolActions.AXE_WAX_OFF))
			if (state.getToolModifiedState(context.getLevel(), context.getClickedPos(), context.getPlayer(), context.getItemInHand(), action) != null)
				return true;
		return false;
	}

	@Override
	public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
		super.appendHoverText(stack, level, tooltip, flag);
		tooltip.add(new TranslatableComponent("tooltip.double_axes.sneak"));
		tooltip.add(new TranslatableComponent("tooltip.double_axes.preview"));
	}
}
