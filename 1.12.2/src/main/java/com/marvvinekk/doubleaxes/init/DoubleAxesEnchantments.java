package com.marvvinekk.doubleaxes.init;

import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.event.RegistryEvent;

import net.minecraft.init.Enchantments;
import net.minecraft.enchantment.Enchantment;

import com.marvvinekk.doubleaxes.enchantment.FamilyEnchantment;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

@Mod.EventBusSubscriber(modid = DoubleAxesMod.MODID)
public final class DoubleAxesEnchantments {
	private DoubleAxesEnchantments() {
	}

	@SubscribeEvent
	public static void registerEnchantments(RegistryEvent.Register<Enchantment> event) {
		IForgeRegistry<Enchantment> registry = event.getRegistry();
		registry.register(new FamilyEnchantment("seismic_shift", true, true, 1, 5));
		registry.register(new FamilyEnchantment("tunneler", true, false, 2, 5));
		registry.register(new FamilyEnchantment("magnetism", true, false, 1, 5));
		registry.register(new FamilyEnchantment("molten_core", true, false, 1, 2, Enchantments.SILK_TOUCH));
		registry.register(new FamilyEnchantment("radiance", true, false, 1, 5));
		registry.register(new FamilyEnchantment("timber", false, false, 1, 2));
		registry.register(new FamilyEnchantment("whirlwind", false, true, 1, 1));
	}
}
