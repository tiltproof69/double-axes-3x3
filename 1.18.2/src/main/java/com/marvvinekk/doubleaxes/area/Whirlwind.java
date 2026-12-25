package com.marvvinekk.doubleaxes.area;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.common.ToolActions;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.InteractionHand;
import net.minecraft.stats.Stats;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;

import javax.annotation.Nullable;

import com.marvvinekk.doubleaxes.init.DoubleAxesItems;

public final class Whirlwind {
	public static final double RANGE = 16.0D;

	private Whirlwind() {
	}

	public static boolean hasIt(ItemStack stack) {
		return AxeConfig.WHIRLWIND.get() && AxeArea.isDoubleAxe(stack) && AxeArea.level(stack, "whirlwind") > 0;
	}

	@Nullable
	public static LivingEntity target(Player player) {
		Vec3 eye = AxeArea.eyes(player);
		Vec3 look = player.getViewVector(1.0F);
		Vec3 end = eye.add(look.scale(RANGE));
		BlockHitResult blocks = player.level.clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
		if (blocks.getType() != HitResult.Type.MISS)
			end = blocks.getLocation();
		AABB search = player.getBoundingBox().expandTowards(look.scale(RANGE)).inflate(1.0D);
		EntityHitResult hit = ProjectileUtil.getEntityHitResult(player, eye, end, search, e -> canHit(player, e), eye.distanceToSqr(end));
		return hit == null ? null : (LivingEntity) hit.getEntity();
	}

	static boolean canHit(Player owner, net.minecraft.world.entity.Entity e) {
		return e instanceof LivingEntity living && living != owner && living.isAlive() && !e.isSpectator() && e.isPickable() && !(e instanceof ArmorStand)
				&& !(e instanceof TamableAnimal pet && pet.isOwnedBy(owner)) && !(e instanceof Player other && !owner.canHarmPlayer(other))
				&& !owner.isPassengerOfSameVehicle(e) && !(e instanceof OwnableEntity owned && owner.getUUID().equals(owned.getOwnerUUID()))
				&& !(e instanceof AbstractHorse horse && owner.getUUID().equals(horse.getOwnerUUID()));
	}

	public static boolean shieldFirst(Player player) {
		return !player.isSecondaryUseActive() && player.getOffhandItem().canPerformAction(ToolActions.SHIELD_BLOCK);
	}

	public static boolean tryThrow(ServerPlayer player, ItemStack stack) {
		if (!hasIt(stack) || shieldFirst(player) || player.getCooldowns().isOnCooldown(stack.getItem()))
			return false;
		LivingEntity target = target(player);
		if (target == null)
			return false;
		ServerLevel level = player.getLevel();
		boolean blazing = AxeArea.level(stack, "radiance") > 0;
		Vec3 from = handPosition(player);
		Vec3 aim = target.position().add(0.0D, target.getBbHeight() * 0.5D, 0.0D);
		Vec3 to = aim.add(aim.subtract(from).normalize().scale(1.5D));
		float damage = (float) (player.getAttributeValue(Attributes.ATTACK_DAMAGE) * AxeConfig.WHIRLWIND_DAMAGE.get());
		WhirlwindEntity.spawn(level, player, stack, from, to, damage, blazing);
		level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.TRIDENT_THROW, SoundSource.PLAYERS, 1.0F, 0.75F);
		if (blazing)
			level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.BLAZE_SHOOT, SoundSource.PLAYERS, 0.5F, 0.9F);
		for (RegistryObject<Item> axe : DoubleAxesItems.DOUBLE_AXES.values())
			player.getCooldowns().addCooldown(axe.get(), AxeConfig.WHIRLWIND_COOLDOWN.get());
		player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
		stack.hurtAndBreak(AxeConfig.WHIRLWIND_COST.get(), player, e -> e.broadcastBreakEvent(EquipmentSlot.MAINHAND));
		player.swing(InteractionHand.MAIN_HAND, true);
		return true;
	}

	private static Vec3 handPosition(Player player) {
		Vec3 look = player.getViewVector(1.0F);
		Vec3 right = look.cross(new Vec3(0.0D, 1.0D, 0.0D));
		right = right.lengthSqr() < 1.0E-4D ? new Vec3(1.0D, 0.0D, 0.0D) : right.normalize();
		double side = player.getMainArm() == HumanoidArm.RIGHT ? 0.38D : -0.38D;
		return AxeArea.eyes(player).add(look.scale(0.6D)).add(right.scale(side)).add(0.0D, -0.32D, 0.0D);
	}
}
