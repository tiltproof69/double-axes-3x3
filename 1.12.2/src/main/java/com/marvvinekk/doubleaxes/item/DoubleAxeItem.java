package com.marvvinekk.doubleaxes.item;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemAxe;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.resources.I18n;
import net.minecraft.block.state.IBlockState;

import javax.annotation.Nullable;

import java.util.List;

import com.marvvinekk.doubleaxes.init.DoubleAxesTabs;
import com.marvvinekk.doubleaxes.area.AxeBreaking;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public class DoubleAxeItem extends ItemAxe {
	public DoubleAxeItem(DoubleAxeTier tier) {
		super(tier.tier(), tier.attackDamage(), tier.attackSpeed());
		setUnlocalizedName(DoubleAxesMod.MODID + "." + tier.id());
		setRegistryName(DoubleAxesMod.MODID, tier.id());
		setCreativeTab(CreativeTabs.TOOLS);
	}

	@Override
	protected boolean isInCreativeTab(CreativeTabs tab) {
		return DoubleAxesTabs.shows(tab);
	}

	@Override
	public boolean onBlockDestroyed(ItemStack stack, World world, IBlockState state, BlockPos pos, EntityLivingBase entity) {
		boolean result = super.onBlockDestroyed(stack, world, state, pos, entity);
		AxeBreaking.afterMine(world, pos, entity, stack);
		return result;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
		super.addInformation(stack, world, tooltip, flag);
		tooltip.add(I18n.format("tooltip.double_axes.sneak"));
		tooltip.add(I18n.format("tooltip.double_axes.preview"));
	}
}
