package com.marvvinekk.doubleaxes.init;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.registries.ForgeRegistries;

import com.marvvinekk.doubleaxes.area.WhirlwindEntity;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class DoubleAxesEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, DoubleAxesMod.MODID);
	public static final RegistryObject<EntityType<WhirlwindEntity>> WHIRLWIND = REGISTRY.register("whirlwind",
			() -> EntityType.Builder.<WhirlwindEntity>of(WhirlwindEntity::new, MobCategory.MISC).sized(0.5F, 0.5F).noSave().fireImmune().clientTrackingRange(8).updateInterval(Integer.MAX_VALUE).build("whirlwind"));

	private DoubleAxesEntities() {
	}
}
