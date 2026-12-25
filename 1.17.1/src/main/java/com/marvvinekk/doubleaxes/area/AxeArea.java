package com.marvvinekk.doubleaxes.area;

import net.minecraftforge.common.ForgeTagHandler;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.Tag;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import java.util.Map;

import java.util.Set;
import java.util.List;
import java.util.LinkedHashSet;
import java.util.HashSet;
import java.util.Deque;
import java.util.ArrayList;
import java.util.ArrayDeque;

import com.marvvinekk.doubleaxes.DoubleAxesMod;

public final class AxeArea {
	public static final Tag.Named<Block> BLACKLIST = ForgeTagHandler.createOptionalTag(ForgeRegistries.BLOCKS, new ResourceLocation(DoubleAxesMod.MODID, "blacklist"));
	public static final Tag.Named<Block> FAMILY_BLACKLIST = ForgeTagHandler.createOptionalTag(ForgeRegistries.BLOCKS, new ResourceLocation("marvvinekk", "area_blacklist"));
	private static final int TIMBER_SEARCH = 1024;
	private static final int TIMBER_CANOPY = 3;
	private static final int TIMBER_WART = 6;

	private AxeArea() {
	}

	public static void init() {
	}

	public static boolean isDoubleAxe(ItemStack stack) {
		if (stack.isEmpty())
			return false;
		ResourceLocation id = ForgeRegistries.ITEMS.getKey(stack.getItem());
		return DoubleAxesMod.MODID.equals(id.getNamespace()) && id.getPath().endsWith("_double_axe");
	}

	public static int level(ItemStack stack, String enchantment) {
		if (stack.isEmpty())
			return 0;
		int best = 0;
		for (Map.Entry<Enchantment, Integer> entry : EnchantmentHelper.getEnchantments(stack).entrySet()) {
			ResourceLocation id = ForgeRegistries.ENCHANTMENTS.getKey(entry.getKey());
			if (id != null && enchantment.equals(id.getPath()) && Family.isFamily(id.getNamespace()))
				best = Math.max(best, entry.getValue());
		}
		return best;
	}

	public static int radius(ItemStack stack) {
		return level(stack, "seismic_shift") > 0 ? 2 : 1;
	}

	public static int depth(ItemStack stack) {
		return 1 + Math.min(2, level(stack, "tunneler"));
	}

	public static boolean isAxeBlock(BlockState state) {
		return state.is(BlockTags.MINEABLE_WITH_AXE);
	}

	public static boolean canStartArea(BlockGetter level, BlockPos pos, BlockState state) {
		return isAxeBlock(state) && state.getDestroySpeed(level, pos) > 0F;
	}

	public static boolean hasTimber(ItemStack tool) {
		return AxeConfig.TIMBER.get() && level(tool, "timber") > 0;
	}

	public static boolean isAreaMineable(BlockGetter level, BlockPos pos, BlockState state) {
		return isAxeBlock(state) && state.getDestroySpeed(level, pos) > 0F && !isProtected(state) && level.getBlockEntity(pos) == null;
	}

	public static boolean canSweep(BlockGetter level, Player player, BlockPos pos, BlockState state) {
		return isAreaMineable(level, pos, state) && player.hasCorrectToolForDrops(state);
	}

	public static boolean isProtected(BlockState state) {
		if (state.is(BLACKLIST) || state.is(FAMILY_BLACKLIST))
			return true;
		String key = ForgeRegistries.BLOCKS.getKey(state.getBlock()).toString();
		return key.contains("waystone") || key.contains("waypoint");
	}

	public static Vec3 eyes(Entity entity) {
		Vec3 eye = entity.getEyePosition(1.0F);
		Entity mount = entity.getVehicle();
		if (mount == null || entity.getY() != mount.getY())
			return eye;
		return eye.add(0.0D, mount.getPassengersRidingOffset() + entity.getMyRidingOffset(), 0.0D);
	}

	public static Direction targetedFace(Entity entity, BlockGetter level, BlockPos pos, BlockState state) {
		Direction clicked = DigSide.of(entity, pos);
		if (clicked != null)
			return clicked;
		Vec3 eye = eyes(entity);
		Vec3 end = eye.add(entity.getViewVector(1.0F).scale(16.0D));
		VoxelShape shape = state.getShape(level, pos, CollisionContext.of(entity));
		BlockHitResult hit = shape.isEmpty() ? null : shape.clip(eye, end, pos);
		if (hit == null)
			hit = Shapes.block().clip(eye, end, pos);
		if (hit != null)
			return hit.getDirection();
		Vec3 d = eye.subtract(Vec3.atCenterOf(pos));
		double ax = Math.abs(d.x), ay = Math.abs(d.y), az = Math.abs(d.z);
		if (ay >= ax && ay >= az)
			return d.y > 0 ? Direction.UP : Direction.DOWN;
		if (ax >= az)
			return d.x > 0 ? Direction.EAST : Direction.WEST;
		return d.z > 0 ? Direction.SOUTH : Direction.NORTH;
	}

	public static List<BlockPos> plane(BlockPos origin, Direction face, int radius) {
		List<BlockPos> positions = new ArrayList<>();
		for (int a = -radius; a <= radius; a++) {
			for (int b = -radius; b <= radius; b++) {
				positions.add(switch (face.getAxis()) {
					case Y -> origin.offset(a, 0, b);
					case Z -> origin.offset(a, b, 0);
					case X -> origin.offset(0, a, b);
				});
			}
		}
		return positions;
	}

	public static List<BlockPos> box(BlockPos origin, Direction face, ItemStack tool) {
		List<BlockPos> positions = new ArrayList<>();
		int radius = radius(tool);
		int depth = depth(tool);
		for (int d = 0; d < depth; d++)
			for (BlockPos pos : plane(origin.relative(face.getOpposite(), d), face, radius))
				if (!pos.equals(origin))
					positions.add(pos);
		return positions;
	}

	public static Set<BlockPos> area(BlockGetter level, Player player, BlockPos origin, BlockState originState, Direction face, ItemStack tool) {
		Set<BlockPos> result = new LinkedHashSet<>();
		if (AxeConfig.AREA.get())
			for (BlockPos pos : box(origin, face, tool))
				if (canSweep(level, player, pos, level.getBlockState(pos)))
					result.add(pos);
		if (hasTimber(tool))
			result.addAll(timberLogs(level, player, origin, originState));
		return result;
	}

	private static final ThreadLocal<Boolean> BALANCING = ThreadLocal.withInitial(() -> false);

	public static float balancedSpeed(Player player, BlockGetter level, BlockPos pos, BlockState state, float speed) {
		if (BALANCING.get() || player.isShiftKeyDown() || player.isCreative() || player.isSpectator())
			return speed;
		ItemStack tool = player.getMainHandItem();
		if (!isDoubleAxe(tool) || !canStartArea(level, pos, state))
			return speed;
		BALANCING.set(true);
		try {
			float own = state.getDestroyProgress(player, level, pos);
			if (own <= 0.0F)
				return speed;
			float slowest = own;
			for (BlockPos p : area(level, player, pos, state, targetedFace(player, level, pos, state), tool))
				slowest = Math.min(slowest, level.getBlockState(p).getDestroyProgress(player, level, p));
			return slowest < own ? speed * slowest / own : speed;
		} finally {
			BALANCING.set(false);
		}
	}

	public static Set<BlockPos> timberLogs(BlockGetter level, Player player, BlockPos origin, BlockState originState) {
		String path = ForgeRegistries.BLOCKS.getKey(originState.getBlock()).getPath();
		if (!originState.is(BlockTags.LOGS) || path.startsWith("stripped_") || path.endsWith("_wood") || path.endsWith("_hyphae"))
			return Set.of();
		Block log = originState.getBlock();
		int limit = AxeConfig.TIMBER_LIMIT.get();
		Set<BlockPos> logs = new LinkedHashSet<>();
		Set<BlockPos> seen = new HashSet<>();
		Deque<BlockPos> queue = new ArrayDeque<>();
		seen.add(origin.immutable());
		queue.add(origin.immutable());
		int top = origin.getY();
		while (!queue.isEmpty() && seen.size() < TIMBER_SEARCH) {
			BlockPos from = queue.poll();
			for (BlockPos next : BlockPos.betweenClosed(from.offset(-1, -1, -1), from.offset(1, 1, 1))) {
				BlockState state = level.getBlockState(next);
				if (!state.is(log) || seen.size() >= TIMBER_SEARCH || seen.contains(next) || !canSweep(level, player, next, state))
					continue;
				BlockPos pos = next.immutable();
				seen.add(pos);
				queue.add(pos);
				top = Math.max(top, pos.getY());
				if (logs.size() < limit)
					logs.add(pos);
			}
		}
		return hasCanopy(level, seen, top, path.endsWith("_stem")) ? logs : Set.of();
	}

	private static boolean hasCanopy(BlockGetter level, Set<BlockPos> logs, int top, boolean fungus) {
		Set<BlockPos> leaves = new HashSet<>(), warts = new HashSet<>();
		for (BlockPos log : logs) {
			if (log.getY() < top - 2)
				continue;
			for (BlockPos next : BlockPos.betweenClosed(log.offset(-1, -1, -1), log.offset(1, 1, 1))) {
				BlockState state = level.getBlockState(next);
				if (TimberCare.isNaturalLeaf(state) && leaves.add(next.immutable()) && leaves.size() >= TIMBER_CANOPY)
					return true;
				if (fungus && state.is(BlockTags.WART_BLOCKS) && warts.add(next.immutable()) && warts.size() >= TIMBER_WART)
					return true;
			}
		}
		return false;
	}
}
