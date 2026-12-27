package com.marvvinekk.doubleaxes.mixin;

import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.player.AbstractClientPlayer;

import com.marvvinekk.doubleaxes.area.EmptyHand;

@Mixin(ItemInHandRenderer.class)
public abstract class FirstPersonHandMixin {
	@ModifyVariable(method = "renderArmWithItem", at = @At("HEAD"), argsOnly = true, require = 0)
	private ItemStack doubleAxes$emptyHand(ItemStack stack, AbstractClientPlayer player, float partialTick, float pitch, InteractionHand hand) {
		return hand == InteractionHand.MAIN_HAND ? EmptyHand.shown(player, stack) : stack;
	}
}
