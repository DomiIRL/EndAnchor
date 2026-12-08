//? if >=26.4 {
/*package dev.svrt.domiirl.just_end_anchor.common.blocks;

import com.mojang.serialization.MapCodec;
import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;

// Put in front of an ender pearl's dispense behaviours by DispenserBlockMixin; never written to data, so the
// codec only satisfies the interface
public final class EndAnchorDispenseBehavior implements DispenseBehavior {

	public static final EndAnchorDispenseBehavior INSTANCE = new EndAnchorDispenseBehavior();

	private EndAnchorDispenseBehavior() {
	}

	@Override
	public DispenseResult execute(BlockSource blockSource, ItemStack itemStack) {
		BlockPos blockPos = blockSource.pos().relative(blockSource.state().getValue(DispenserBlock.FACING));
		ServerLevel level = blockSource.level();
		if (!level.getBlockState(blockPos).is(ModBlocks.END_ANCHOR)) {
			return DispenseResult.failure();
		}
		if (!EndAnchorBlock.chargeFromDispenser(level, blockPos)) {
			return DispenseResult.stoppingFailure();
		}
		itemStack.shrink(1);
		return DispenseResult.success(itemStack);
	}

	@Override
	public MapCodec<EndAnchorDispenseBehavior> codec() {
		return MapCodec.unit(INSTANCE);
	}

}
*///?}
