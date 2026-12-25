package com.marvvinekk.doubleaxes.item;

import com.marvvinekk.doubleaxes.area.AreaUse;
import net.minecraftforge.common.ToolType;

import net.minecraft.block.BlockState;
import net.minecraft.world.World;
import net.minecraft.item.ItemUseContext;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.AxeItem;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.ActionResultType;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.math.BlockPos;

import java.util.List;

import com.marvvinekk.doubleaxes.init.DoubleAxesTabs;
import com.marvvinekk.doubleaxes.area.AxeConfig;
import com.marvvinekk.doubleaxes.area.AxeBreaking;
import com.marvvinekk.doubleaxes.area.AxeArea;

public class DoubleAxeItem extends AxeItem {
	public DoubleAxeItem(DoubleAxeTier tier) {
		super(tier.tier(), tier.attackDamage(), tier.attackSpeed(), tier.fireResistant() ? new Item.Properties().isImmuneToFire() : new Item.Properties());
	}

	@Override
	protected boolean isInGroup(ItemGroup tab) {
		return DoubleAxesTabs.shows(tab);
	}

	@Override
	public boolean onBlockDestroyed(ItemStack stack, World level, BlockState state, BlockPos pos, LivingEntity entity) {
		boolean result = super.onBlockDestroyed(stack, level, state, pos, entity);
		AxeBreaking.afterMine(level, pos, entity, stack);
		return result;
	}

	@Override
	public ActionResultType onItemUse(ItemUseContext context) {
		World level = context.getWorld();
		BlockPos origin = context.getPos();
		boolean strip = level.getBlockState(origin).getToolModifiedState(level, origin, context.getPlayer(), context.getItem(), ToolType.AXE) != null;
		ActionResultType result = super.onItemUse(context);
		if (strip && AxeConfig.AREA.get() && result.isSuccessOrConsume() && !level.isRemote() && context.getPlayer() instanceof ServerPlayerEntity && !context.getPlayer().isSneaking()) {
			ServerPlayerEntity player = (ServerPlayerEntity) context.getPlayer();
			for (BlockPos pos : AxeArea.plane(origin, context.getFace(), AxeArea.radius(context.getItem()))) {
				if (pos.equals(origin))
					continue;
				BlockState stripped = level.getBlockState(pos).getToolModifiedState(level, pos, player, context.getItem(), ToolType.AXE);
				if (stripped != null && AreaUse.allowed(player, level, context.getHand(), pos, context.getFace(), context.getItem()))
					level.setBlockState(pos, stripped, 11);
			}
		}
		return result;
	}

	public static boolean changes(ItemUseContext context) {
		return context.getWorld().getBlockState(context.getPos()).getToolModifiedState(context.getWorld(), context.getPos(), context.getPlayer(), context.getItem(), ToolType.AXE) != null;
	}

	@Override
	public void addInformation(ItemStack stack, World level, List<ITextComponent> tooltip, ITooltipFlag flag) {
		super.addInformation(stack, level, tooltip, flag);
		tooltip.add(new TranslationTextComponent("tooltip.double_axes.sneak"));
		tooltip.add(new TranslationTextComponent("tooltip.double_axes.preview"));
	}
}
