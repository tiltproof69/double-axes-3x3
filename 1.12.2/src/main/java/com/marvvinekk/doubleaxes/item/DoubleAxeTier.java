package com.marvvinekk.doubleaxes.item;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.common.util.EnumHelper;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;

public enum DoubleAxeTier {
	WOODEN("wooden", false, 65, 1.5F, 7.0F, -3.3F, 15, 0),
	STONE("stone", false, 144, 3.0F, 9.0F, -3.3F, 5, 1),
	GOLDEN("golden", false, 35, 9.0F, 7.0F, -3.1F, 22, 1),
	IRON("iron", false, 275, 4.5F, 9.0F, -3.2F, 14, 2),
	DIAMOND("diamond", false, 1717, 6.0F, 9.0F, -3.1F, 10, 3),
	ENHANCED_WOODEN("wooden", true, 77, 2.5F, 8.0F, -3.2F, 17, 0),
	ENHANCED_STONE("stone", true, 170, 4.5F, 10.0F, -3.2F, 7, 1),
	ENHANCED_GOLDEN("golden", true, 42, 12.5F, 8.0F, -3.0F, 24, 1),
	ENHANCED_IRON("iron", true, 325, 6.5F, 10.0F, -3.1F, 16, 2),
	ENHANCED_DIAMOND("diamond", true, 2029, 8.5F, 10.0F, -3.0F, 12, 3);

	private final String material;
	private final boolean enhanced;
	private final float attackDamage;
	private final float attackSpeed;
	private final Item.ToolMaterial tier;

	DoubleAxeTier(String material, boolean enhanced, int uses, float speed, float attackDamage, float attackSpeed, int enchantability, int harvestLevel) {
		this.material = material;
		this.enhanced = enhanced;
		this.attackDamage = attackDamage;
		this.attackSpeed = attackSpeed;
		this.tier = EnumHelper.addToolMaterial("DOUBLE_AXES_" + name(), harvestLevel, uses, speed, 0.0F, enchantability);
	}

	public String id() {
		return (enhanced ? "enhanced_" : "") + material + "_double_axe";
	}

	public Item.ToolMaterial tier() {
		if (tier.getRepairItemStack().isEmpty())
			tier.setRepairItem(repair());
		return tier;
	}

	private ItemStack repair() {
		switch (material) {
			case "wooden" :
				return new ItemStack(Blocks.PLANKS, 1, OreDictionary.WILDCARD_VALUE);
			case "stone" :
				return new ItemStack(Blocks.COBBLESTONE);
			case "golden" :
				return new ItemStack(Items.GOLD_INGOT);
			case "iron" :
				return new ItemStack(Items.IRON_INGOT);
			default :
				return new ItemStack(Items.DIAMOND);
		}
	}

	public float attackDamage() {
		return attackDamage;
	}

	public float attackSpeed() {
		return attackSpeed;
	}
}
