package com.marvvinekk.doubleaxes.area;

import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.RegistryEvent;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.block.Block;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Queue;

import com.marvvinekk.doubleaxes.DoubleAxesMod;

@Mod.EventBusSubscriber(modid = DoubleAxesMod.MODID)
public final class AxeEvents {
	public static Block AXE_LIGHT;
	private static final Queue<Runnable> LATER = new ConcurrentLinkedQueue<>();

	private AxeEvents() {
	}

	static void later(Runnable task) {
		LATER.add(task);
	}

	@SubscribeEvent
	public static void registerBlocks(RegistryEvent.Register<Block> event) {
		AXE_LIGHT = new AxeLightBlock();
		event.getRegistry().register(AXE_LIGHT);
	}

	@SubscribeEvent
	public static void registerEntities(RegistryEvent.Register<EntityEntry> event) {
		event.getRegistry().register(EntityEntryBuilder.create().entity(WhirlwindEntity.class).id(new ResourceLocation(DoubleAxesMod.MODID, "whirlwind"), 1)
				.name(DoubleAxesMod.MODID + ".whirlwind").tracker(64, 20, false).build());
	}

	@SubscribeEvent(priority = EventPriority.HIGHEST)
	public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
		DigSide.clicked(event.getEntityPlayer(), event.getPos(), event.getFace());
	}

	@SubscribeEvent(priority = EventPriority.LOW)
	public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
		if (event.getPos() != null)
			event.setNewSpeed(AxeArea.balancedSpeed(event.getEntityPlayer(), event.getEntityPlayer().world, event.getPos(), event.getState(), event.getNewSpeed()));
	}

	@SubscribeEvent
	public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
		if (event.getHand() == EnumHand.MAIN_HAND && event.getEntityPlayer() instanceof EntityPlayerMP && Whirlwind.tryThrow((EntityPlayerMP) event.getEntityPlayer(), event.getItemStack())) {
			event.setCancellationResult(EnumActionResult.SUCCESS);
			event.setCanceled(true);
		}
	}

	@SubscribeEvent
	public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
		if (event.phase == TickEvent.Phase.END && event.player instanceof EntityPlayerMP) {
			EnchantmentCleaner.tick((EntityPlayerMP) event.player);
			Radiance.tick((EntityPlayerMP) event.player);
		}
	}

	@SubscribeEvent
	public static void onServerTick(TickEvent.ServerTickEvent event) {
		if (event.phase != TickEvent.Phase.END)
			return;
		Runnable task;
		while ((task = LATER.poll()) != null)
			task.run();
	}
}
