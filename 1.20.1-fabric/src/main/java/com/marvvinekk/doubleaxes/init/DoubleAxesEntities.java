package com.marvvinekk.doubleaxes.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import java.util.function.Supplier;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;

import com.marvvinekk.doubleaxes.area.WhirlwindEntity;
import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class DoubleAxesEntities {
	public static final Supplier<EntityType<WhirlwindEntity>> WHIRLWIND = register(BuiltInRegistries.ENTITY_TYPE, "whirlwind",
			() -> EntityType.Builder.<WhirlwindEntity>of(WhirlwindEntity::new, MobCategory.MISC).sized(0.5F, 0.5F).noSave().fireImmune().clientTrackingRange(8).updateInterval(Integer.MAX_VALUE).build("whirlwind"));

	private DoubleAxesEntities() {
	}

	public static void register() {
	}

	private static <V, T extends V> Supplier<T> register(Registry<V> registry, String name, Supplier<T> factory) {
		T value = Registry.register(registry, new ResourceLocation(DoubleAxesMod.MODID, name), factory.get());
		return () -> value;
	}
}
