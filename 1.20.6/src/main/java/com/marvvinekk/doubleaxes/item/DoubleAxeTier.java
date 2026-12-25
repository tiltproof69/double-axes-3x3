package com.marvvinekk.doubleaxes.item;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Items;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.BlockTags;

import java.util.function.Supplier;

public enum DoubleAxeTier {
	WOODEN("wooden", false, 65, 1.5F, 7.0F, -3.3F, 15, BlockTags.INCORRECT_FOR_WOODEN_TOOL, () -> Ingredient.of(ItemTags.PLANKS)),
	STONE("stone", false, 144, 3.0F, 9.0F, -3.3F, 5, BlockTags.INCORRECT_FOR_STONE_TOOL, () -> Ingredient.of(ItemTags.STONE_TOOL_MATERIALS)),
	COPPER("copper", false, 209, 3.75F, 9.0F, -3.3F, 18, BlockTags.INCORRECT_FOR_STONE_TOOL, () -> Ingredient.of(Items.COPPER_INGOT)),
	GOLDEN("golden", false, 35, 9.0F, 7.0F, -3.1F, 22, BlockTags.INCORRECT_FOR_STONE_TOOL, () -> Ingredient.of(Items.GOLD_INGOT)),
	IRON("iron", false, 275, 4.5F, 9.0F, -3.2F, 14, BlockTags.INCORRECT_FOR_IRON_TOOL, () -> Ingredient.of(Items.IRON_INGOT)),
	DIAMOND("diamond", false, 1717, 6.0F, 9.0F, -3.1F, 10, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, () -> Ingredient.of(Items.DIAMOND)),
	NETHERITE("netherite", false, 2234, 7.0F, 10.0F, -3.1F, 15, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, () -> Ingredient.of(Items.NETHERITE_INGOT)),
	ENHANCED_WOODEN("wooden", true, 77, 2.5F, 8.0F, -3.2F, 17, BlockTags.INCORRECT_FOR_WOODEN_TOOL, () -> Ingredient.of(ItemTags.PLANKS)),
	ENHANCED_STONE("stone", true, 170, 4.5F, 10.0F, -3.2F, 7, BlockTags.INCORRECT_FOR_STONE_TOOL, () -> Ingredient.of(ItemTags.STONE_TOOL_MATERIALS)),
	ENHANCED_COPPER("copper", true, 234, 5.5F, 10.0F, -3.2F, 20, BlockTags.INCORRECT_FOR_STONE_TOOL, () -> Ingredient.of(Items.COPPER_INGOT)),
	ENHANCED_GOLDEN("golden", true, 42, 12.5F, 8.0F, -3.0F, 24, BlockTags.INCORRECT_FOR_STONE_TOOL, () -> Ingredient.of(Items.GOLD_INGOT)),
	ENHANCED_IRON("iron", true, 325, 6.5F, 10.0F, -3.1F, 16, BlockTags.INCORRECT_FOR_IRON_TOOL, () -> Ingredient.of(Items.IRON_INGOT)),
	ENHANCED_DIAMOND("diamond", true, 2029, 8.5F, 10.0F, -3.0F, 12, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, () -> Ingredient.of(Items.DIAMOND)),
	ENHANCED_NETHERITE("netherite", true, 2640, 9.5F, 11.0F, -3.0F, 17, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, () -> Ingredient.of(Items.NETHERITE_INGOT));

	private final String material;
	private final boolean enhanced;
	private final float attackDamage;
	private final float attackSpeed;
	private final Tier tier;

	DoubleAxeTier(String material, boolean enhanced, int uses, float speed, float attackDamage, float attackSpeed, int enchantability, TagKey<Block> incorrect, Supplier<Ingredient> repair) {
		this.material = material;
		this.enhanced = enhanced;
		this.attackDamage = attackDamage;
		this.attackSpeed = attackSpeed;
		this.tier = new Tier() {
			@Override
			public int getUses() {
				return uses;
			}

			@Override
			public float getSpeed() {
				return speed;
			}

			@Override
			public float getAttackDamageBonus() {
				return 0;
			}

			@Override
			public TagKey<Block> getIncorrectBlocksForDrops() {
				return incorrect;
			}

			@Override
			public int getEnchantmentValue() {
				return enchantability;
			}

			@Override
			public Ingredient getRepairIngredient() {
				return repair.get();
			}
		};
	}

	public String id() {
		return (enhanced ? "enhanced_" : "") + material + "_double_axe";
	}

	public Tier tier() {
		return tier;
	}

	public float attackDamage() {
		return attackDamage;
	}

	public float attackSpeed() {
		return attackSpeed;
	}

	public boolean fireResistant() {
		return "netherite".equals(material);
	}
}
