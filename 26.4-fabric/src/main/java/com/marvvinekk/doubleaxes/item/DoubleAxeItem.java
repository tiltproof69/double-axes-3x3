package com.marvvinekk.doubleaxes.item;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionResult;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos;

import java.util.function.Consumer;
import java.util.List;

import com.marvvinekk.doubleaxes.area.ToolTransforms;
import com.marvvinekk.doubleaxes.area.AxeConfig;
import com.marvvinekk.doubleaxes.area.AxeBreaking;
import com.marvvinekk.doubleaxes.area.AxeArea;
import com.marvvinekk.doubleaxes.area.AreaUse;

public class DoubleAxeItem extends Item {
	public DoubleAxeItem(DoubleAxeTier tier, Item.Properties properties) {
		super((tier.fireResistant() ? properties.fireResistant() : properties).axe(tier.tier(), tier.attackDamage(), tier.attackSpeed()));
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
		Holder<BlockTransformer> transformer = context.getItemInHand().get(DataComponents.BLOCK_TRANSFORMER);
		boolean strip = ToolTransforms.result(level, origin, context.getClickedFace(), transformer, SoundEvents.AXE_STRIP.unwrapKey().orElseThrow()) != null;
		InteractionResult result = super.useOn(context);
		if (strip && AxeConfig.AREA.get() && result.consumesAction() && !level.isClientSide() && context.getPlayer() instanceof ServerPlayer player && !player.isShiftKeyDown()) {
			for (BlockPos pos : AxeArea.plane(origin, context.getClickedFace(), AxeArea.radius(context.getItemInHand()))) {
				if (pos.equals(origin))
					continue;
				BlockState stripped = ToolTransforms.result(level, pos, context.getClickedFace(), transformer, SoundEvents.AXE_STRIP.unwrapKey().orElseThrow());
				if (stripped != null && AreaUse.allowed(player, level, context.getHand(), pos, context.getClickedFace(), context.getItemInHand()))
					level.setBlock(pos, stripped, 11);
			}
		}
		return result;
	}

	public static boolean changes(UseOnContext context) {
		Holder<BlockTransformer> transformer = context.getItemInHand().get(DataComponents.BLOCK_TRANSFORMER);
		for (Holder<SoundEvent> sound : List.of(SoundEvents.AXE_STRIP, SoundEvents.AXE_SCRAPE, SoundEvents.AXE_WAX_OFF))
			if (ToolTransforms.result(context.getLevel(), context.getClickedPos(), context.getClickedFace(), transformer, sound.unwrapKey().orElseThrow()) != null)
				return true;
		return false;
	}

	@Override
	public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
		super.appendHoverText(stack, context, display, tooltip, flag);
		tooltip.accept(Component.translatable("tooltip.double_axes.sneak"));
		tooltip.accept(Component.translatable("tooltip.double_axes.preview"));
	}
}
