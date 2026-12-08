package dev.svrt.domiirl.just_end_anchor.common.blocks;

import dev.svrt.domiirl.just_end_anchor.common.entities.EndAnchorBlockEntity;
import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlocks;
import dev.svrt.domiirl.just_end_anchor.mixin.RespawnAnchorBlockInvoker;
import net.minecraft.core.BlockPos;
//? if <26.4 {
import net.minecraft.core.dispenser.OptionalDispenseItemBehavior;
import net.minecraft.world.level.block.DispenserBlock;
//?}
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
//? if >=1.20.5 && <1.21.2 {
/*import net.minecraft.world.ItemInteractionResult;
*///?}
//? if >=26.2 {
import net.minecraft.world.entity.EntityTypes;
//?} else {
/*import net.minecraft.world.entity.EntityType;
*///?}
import net.minecraft.world.entity.monster.Endermite;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
//? if >=1.21.11 {
import net.minecraft.world.level.gamerules.GameRules;
//?} else {
/*import net.minecraft.world.level.GameRules;
*///?}
//? if >=1.21.9 {
import net.minecraft.world.level.storage.LevelData;
//?}
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class EndAnchorBlock extends RespawnAnchorBlock implements EntityBlock {

	public EndAnchorBlock(Properties properties) {
		super(properties);
	}

	//? if >=1.21.2 {
	@Override
	protected InteractionResult useItemOn(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand hand, BlockHitResult hitResult) {
		if (tryCharge(itemStack, blockState, level, blockPos, player)) {
			return InteractionResult.SUCCESS;
		}
		if (leaveToOffhand(hand, player, blockState)) {
			return InteractionResult.PASS;
		}
		return InteractionResult.TRY_WITH_EMPTY_HAND;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos blockPos, Player player, BlockHitResult hitResult) {
		return useCharged(blockState, level, blockPos, player);
	}
	//?} else if >=1.20.5 {
	/*@Override
	protected ItemInteractionResult useItemOn(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand hand, BlockHitResult hitResult) {
		if (tryCharge(itemStack, blockState, level, blockPos, player)) {
			return ItemInteractionResult.sidedSuccess(!(level instanceof ServerLevel));
		}
		if (leaveToOffhand(hand, player, blockState)) {
			return ItemInteractionResult.SKIP_DEFAULT_BLOCK_INTERACTION;
		}
		return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos blockPos, Player player, BlockHitResult hitResult) {
		return useCharged(blockState, level, blockPos, player);
	}
	*///?} else {
	/*@Override
	public InteractionResult use(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand hand, BlockHitResult hitResult) {
		ItemStack itemStack = player.getItemInHand(hand);
		if (tryCharge(itemStack, blockState, level, blockPos, player)) {
			return InteractionResult.sidedSuccess(!(level instanceof ServerLevel));
		}
		if (leaveToOffhand(hand, player, blockState)) {
			return InteractionResult.PASS;
		}
		return useCharged(blockState, level, blockPos, player);
	}
	*///?}

	private InteractionResult useCharged(BlockState blockState, Level level, BlockPos blockPos, Player player) {
		if (blockState.getValue(CHARGE) == 0) {
			return InteractionResult.PASS;
		}
		if (!isEnd(level)) {
			if (level instanceof ServerLevel serverLevel) {
				explode(blockState, serverLevel, blockPos);
			}
			//? if >=1.21.2 {
			return InteractionResult.SUCCESS;
			//?} else {
			/*return InteractionResult.sidedSuccess(!(level instanceof ServerLevel));
			*///?}
		}
		if (player instanceof ServerPlayer serverPlayer && setRespawn(serverPlayer, level, blockPos)) {
			level.playSound(null, blockPos.getX() + 0.5, blockPos.getY() + 0.5, blockPos.getZ() + 0.5, SoundEvents.RESPAWN_ANCHOR_SET_SPAWN, SoundSource.BLOCKS, 1.0f, 1.0f);
			//? if >=1.21.2 {
			return InteractionResult.SUCCESS_SERVER;
			//?} else {
			/*return InteractionResult.SUCCESS;
			*///?}
		}
		return InteractionResult.CONSUME;
	}

	// False when the player already respawns here
	private static boolean setRespawn(ServerPlayer player, Level level, BlockPos blockPos) {
		//? if >=1.21.5 {
		//? if >=1.21.9 {
		ServerPlayer.RespawnConfig config = new ServerPlayer.RespawnConfig(LevelData.RespawnData.of(level.dimension(), blockPos, 0.0f, 0.0f), false);
		//?} else {
		/*ServerPlayer.RespawnConfig config = new ServerPlayer.RespawnConfig(level.dimension(), blockPos, 0.0f, false);
		*///?}
		ServerPlayer.RespawnConfig current = player.getRespawnConfig();
		if (current != null && current.isSamePosition(config)) {
			return false;
		}
		player.setRespawnPosition(config, true);
		//?} else {
		/*if (player.getRespawnDimension() == level.dimension() && blockPos.equals(player.getRespawnPosition())) {
			return false;
		}
		player.setRespawnPosition(level.dimension(), blockPos, 0.0f, false, true);
		*///?}
		return true;
	}

	private void explode(BlockState blockState, ServerLevel level, BlockPos blockPos) {
		((RespawnAnchorBlockInvoker) this).justEndAnchor$explode(blockState, level, blockPos);
		if (!mobSpawning(level)) {
			return;
		}

		var random = level.getRandom();
		int endermites = 6 + random.nextInt(6);
		for (int i = 0; i < endermites; i++) {
			//? if >=26.2 {
			Endermite endermite = new Endermite(EntityTypes.ENDERMITE, level);
			//?} else {
			/*Endermite endermite = new Endermite(EntityType.ENDERMITE, level);
			*///?}
			endermite.setPos(blockPos.getX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5);
			endermite.setDeltaMovement(new Vec3(random.nextDouble() * (random.nextBoolean() ? -1 : 1), random.nextDouble(), random.nextDouble() * (random.nextBoolean() ? -1 : 1)));
			level.addFreshEntity(endermite);
		}
	}

	private static boolean mobSpawning(ServerLevel level) {
		//? if >=1.21.11 {
		return level.getGameRules().get(GameRules.SPAWN_MOBS);
		//?} else {
		/*return level.getGameRules().getBoolean(GameRules.RULE_DOMOBSPAWNING);
		*///?}
	}

	private static boolean tryCharge(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player) {
		if (!isRespawnFuel(itemStack) || !canBeCharged(blockState)) {
			return false;
		}
		//? if >=1.20 {
		RespawnAnchorBlock.charge(player, level, blockPos, blockState);
		//?} else {
		/*RespawnAnchorBlock.charge(level, blockPos, blockState);
		*///?}
		if (!player.getAbilities().instabuild) {
			itemStack.shrink(1);
		}
		return true;
	}

	// Charging with the offhand's pearls wins over the main hand's item, like glowstone on a respawn anchor
	private static boolean leaveToOffhand(InteractionHand hand, Player player, BlockState blockState) {
		return hand == InteractionHand.MAIN_HAND && isRespawnFuel(player.getItemInHand(InteractionHand.OFF_HAND)) && canBeCharged(blockState);
	}

	public static boolean isEnd(Level level) {
		return level.dimension().equals(Level.END);
	}

	// Whether a respawn at this position may use the End Anchor there
	public static boolean worksAt(Level level, BlockPos blockPos) {
		return isEnd(level) && level.getBlockState(blockPos).getBlock() instanceof EndAnchorBlock;
	}

	private static boolean isRespawnFuel(ItemStack itemStack) {
		return itemStack.is(Items.ENDER_PEARL);
	}

	private static boolean canBeCharged(BlockState blockState) {
		return blockState.getValue(CHARGE) < 4;
	}

	@Nullable
	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new EndAnchorBlockEntity(pos, state);
	}

	// A dispenser's ender pearl charges the anchor in front of it; false when it is full
	public static boolean chargeFromDispenser(ServerLevel level, BlockPos blockPos) {
		BlockState blockState = level.getBlockState(blockPos);
		if (!canBeCharged(blockState)) {
			return false;
		}
		//? if >=1.20 {
		charge(null, level, blockPos, blockState);
		//?} else {
		/*charge(level, blockPos, blockState);
		*///?}
		return true;
	}

	// From 26.4 dispensers read their behaviours from the item, see DispenserBlockMixin
	//? if <26.4 {
	static {
		DispenserBlock.registerBehavior(Items.ENDER_PEARL, new OptionalDispenseItemBehavior() {

			@Override
			//? if >=1.20.3 {
			protected ItemStack execute(net.minecraft.core.dispenser.BlockSource blockSource, ItemStack itemStack) {
				BlockPos blockPos = blockSource.pos().relative(blockSource.state().getValue(DispenserBlock.FACING));
				ServerLevel level = blockSource.level();
			//?} else {
			/*protected ItemStack execute(net.minecraft.core.BlockSource blockSource, ItemStack itemStack) {
				BlockPos blockPos = blockSource.getPos().relative(blockSource.getBlockState().getValue(DispenserBlock.FACING));
				ServerLevel level = blockSource.getLevel();
			*///?}
				if (!level.getBlockState(blockPos).is(ModBlocks.END_ANCHOR)) {
					return super.execute(blockSource, itemStack);
				}
				boolean charged = chargeFromDispenser(level, blockPos);
				this.setSuccess(charged);
				if (charged) {
					itemStack.shrink(1);
				}
				return itemStack;
			}
		});
	}
	//?}

}
