package com.marvvinekk.doubleaxes.area;

import net.minecraftforge.common.ForgeTagHandler;
import net.minecraft.util.math.shapes.VoxelShape;
import net.minecraft.util.math.shapes.VoxelShapes;
import net.minecraft.util.math.shapes.ISelectionContext;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.block.BlockState;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockReader;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.ResourceLocation;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.common.Tags;
import net.minecraft.block.material.Material;

import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;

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
	public static final Tags.IOptionalNamedTag<Block> BLACKLIST = ForgeTagHandler.createOptionalTag(ForgeRegistries.BLOCKS, new ResourceLocation(DoubleAxesMod.MODID, "blacklist"));
	public static final Tags.IOptionalNamedTag<Block> FAMILY_BLACKLIST = ForgeTagHandler.createOptionalTag(ForgeRegistries.BLOCKS, new ResourceLocation("marvvinekk", "area_blacklist"));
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
		if (state.getHarvestTool() == ToolType.AXE)
			return true;
		Material material = state.getMaterial();
		return state.getHarvestTool() == null && (material == Material.WOOD || material == Material.NETHER_WOOD || material == Material.BAMBOO || material == Material.GOURD);
	}

	public static boolean canStartArea(IBlockReader level, BlockPos pos, BlockState state) {
		return isAxeBlock(state) && state.getBlockHardness(level, pos) > 0F;
	}

	public static boolean hasTimber(ItemStack tool) {
		return AxeConfig.TIMBER.get() && level(tool, "timber") > 0;
	}

	public static boolean isAreaMineable(IBlockReader level, BlockPos pos, BlockState state) {
		return isAxeBlock(state) && state.getBlockHardness(level, pos) > 0F && !isProtected(state) && level.getTileEntity(pos) == null;
	}

	public static boolean canSweep(IBlockReader level, PlayerEntity player, BlockPos pos, BlockState state) {
		return isAreaMineable(level, pos, state) && player.func_234569_d_(state);
	}

	public static boolean isProtected(BlockState state) {
		if (state.isIn(BLACKLIST) || state.isIn(FAMILY_BLACKLIST))
			return true;
		String key = ForgeRegistries.BLOCKS.getKey(state.getBlock()).toString();
		return key.contains("waystone") || key.contains("waypoint");
	}

	public static Vector3d eyes(Entity entity) {
		Vector3d eye = entity.getEyePosition(1.0F);
		Entity mount = entity.getRidingEntity();
		if (mount == null || entity.getPosY() != mount.getPosY())
			return eye;
		return eye.add(0.0D, mount.getMountedYOffset() + entity.getYOffset(), 0.0D);
	}

	public static Direction targetedFace(Entity entity, IBlockReader level, BlockPos pos, BlockState state) {
		Direction clicked = DigSide.of(entity, pos);
		if (clicked != null)
			return clicked;
		Vector3d eye = eyes(entity);
		Vector3d end = eye.add(entity.getLook(1.0F).scale(16.0D));
		VoxelShape shape = state.getShape(level, pos, ISelectionContext.forEntity(entity));
		BlockRayTraceResult hit = shape.isEmpty() ? null : shape.rayTrace(eye, end, pos);
		if (hit == null)
			hit = VoxelShapes.fullCube().rayTrace(eye, end, pos);
		if (hit != null)
			return hit.getFace();
		Vector3d d = eye.subtract(Vector3d.copyCentered(pos));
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
				Direction.Axis axis = face.getAxis();
				positions.add(axis == Direction.Axis.Y ? origin.add(a, 0, b) : axis == Direction.Axis.Z ? origin.add(a, b, 0) : origin.add(0, a, b));
			}
		}
		return positions;
	}

	public static List<BlockPos> box(BlockPos origin, Direction face, ItemStack tool) {
		List<BlockPos> positions = new ArrayList<>();
		int radius = radius(tool);
		int depth = depth(tool);
		for (int d = 0; d < depth; d++)
			for (BlockPos pos : plane(origin.offset(face.getOpposite(), d), face, radius))
				if (!pos.equals(origin))
					positions.add(pos);
		return positions;
	}

	public static Set<BlockPos> area(IBlockReader level, PlayerEntity player, BlockPos origin, BlockState originState, Direction face, ItemStack tool) {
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

	public static float balancedSpeed(PlayerEntity player, IBlockReader level, BlockPos pos, BlockState state, float speed) {
		if (BALANCING.get() || player.isSneaking() || player.isCreative() || player.isSpectator())
			return speed;
		ItemStack tool = player.getHeldItemMainhand();
		if (!isDoubleAxe(tool) || !canStartArea(level, pos, state))
			return speed;
		BALANCING.set(true);
		try {
			float own = state.getPlayerRelativeBlockHardness(player, level, pos);
			if (own <= 0.0F)
				return speed;
			float slowest = own;
			for (BlockPos p : area(level, player, pos, state, targetedFace(player, level, pos, state), tool))
				slowest = Math.min(slowest, level.getBlockState(p).getPlayerRelativeBlockHardness(player, level, p));
			return slowest < own ? speed * slowest / own : speed;
		} finally {
			BALANCING.set(false);
		}
	}

	public static Set<BlockPos> timberLogs(IBlockReader level, PlayerEntity player, BlockPos origin, BlockState originState) {
		String path = ForgeRegistries.BLOCKS.getKey(originState.getBlock()).getPath();
		if (!originState.isIn(BlockTags.LOGS) || path.startsWith("stripped_") || path.endsWith("_wood") || path.endsWith("_hyphae"))
			return new HashSet<>();
		Block log = originState.getBlock();
		int limit = AxeConfig.TIMBER_LIMIT.get();
		Set<BlockPos> logs = new LinkedHashSet<>();
		Set<BlockPos> seen = new HashSet<>();
		Deque<BlockPos> queue = new ArrayDeque<>();
		seen.add(origin.toImmutable());
		queue.add(origin.toImmutable());
		int top = origin.getY();
		while (!queue.isEmpty() && seen.size() < TIMBER_SEARCH) {
			BlockPos from = queue.poll();
			for (BlockPos next : BlockPos.getAllInBoxMutable(from.add(-1, -1, -1), from.add(1, 1, 1))) {
				BlockState state = level.getBlockState(next);
				if (state.getBlock() != log || seen.size() >= TIMBER_SEARCH || seen.contains(next) || !canSweep(level, player, next, state))
					continue;
				BlockPos pos = next.toImmutable();
				seen.add(pos);
				queue.add(pos);
				top = Math.max(top, pos.getY());
				if (logs.size() < limit)
					logs.add(pos);
			}
		}
		return hasCanopy(level, seen, top, path.endsWith("_stem")) ? logs : new HashSet<BlockPos>();
	}

	private static boolean hasCanopy(IBlockReader level, Set<BlockPos> logs, int top, boolean fungus) {
		Set<BlockPos> leaves = new HashSet<>(), warts = new HashSet<>();
		for (BlockPos log : logs) {
			if (log.getY() < top - 2)
				continue;
			for (BlockPos next : BlockPos.getAllInBoxMutable(log.add(-1, -1, -1), log.add(1, 1, 1))) {
				BlockState state = level.getBlockState(next);
				if (TimberCare.isNaturalLeaf(state) && leaves.add(next.toImmutable()) && leaves.size() >= TIMBER_CANOPY)
					return true;
				if (fungus && state.isIn(BlockTags.WART_BLOCKS) && warts.add(next.toImmutable()) && warts.size() >= TIMBER_WART)
					return true;
			}
		}
		return false;
	}
}
