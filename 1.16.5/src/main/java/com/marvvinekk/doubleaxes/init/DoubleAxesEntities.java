package com.marvvinekk.doubleaxes.init;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.RegistryObject;

import net.minecraft.entity.EntityClassification;
import net.minecraft.entity.EntityType;
import net.minecraftforge.registries.ForgeRegistries;

import com.marvvinekk.doubleaxes.area.WhirlwindEntity;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class DoubleAxesEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITIES, DoubleAxesMod.MODID);
	public static final RegistryObject<EntityType<WhirlwindEntity>> WHIRLWIND = REGISTRY.register("whirlwind",
			() -> EntityType.Builder.<WhirlwindEntity>create(WhirlwindEntity::new, EntityClassification.MISC).size(0.5F, 0.5F).disableSerialization().immuneToFire().trackingRange(8).func_233608_b_(Integer.MAX_VALUE).build("whirlwind"));

	private DoubleAxesEntities() {
	}
}
