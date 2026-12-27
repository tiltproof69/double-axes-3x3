package com.marvvinekk.doubleaxes.mixin;

import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.entity.player.Player;

import com.marvvinekk.doubleaxes.area.AxeBalance;

@Mixin(Player.class)
public abstract class PlayerMixin {
	@ModifyVariable(method = "getDestroySpeed", at = @At(value = "RETURN", shift = At.Shift.BEFORE), ordinal = 0)
	private float double_axes$slowestBlock(float speed) {
		return AxeBalance.apply((Player) (Object) this, speed);
	}
}
