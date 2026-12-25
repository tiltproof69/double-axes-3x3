package com.marvvinekk.doubleaxes.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import com.marvvinekk.doubleaxes.area.WhirlwindEntity;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class DoubleAxesEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, DoubleAxesMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<WhirlwindEntity>> WHIRLWIND = REGISTRY.register("whirlwind",
			() -> EntityType.Builder.<WhirlwindEntity>of(WhirlwindEntity::new, MobCategory.MISC).sized(0.5F, 0.5F).noSave().fireImmune().clientTrackingRange(8).updateInterval(Integer.MAX_VALUE).build(ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(DoubleAxesMod.MODID, "whirlwind"))));

	private DoubleAxesEntities() {
	}
}
