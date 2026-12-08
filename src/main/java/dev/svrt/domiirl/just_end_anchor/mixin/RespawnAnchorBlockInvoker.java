package dev.svrt.domiirl.just_end_anchor.mixin;

import net.minecraft.core.BlockPos;
//? if >=1.21.11 {
import net.minecraft.server.level.ServerLevel;
//?} else {
/*import net.minecraft.world.level.Level;
*///?}
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(RespawnAnchorBlock.class)
public interface RespawnAnchorBlockInvoker {

	//? if >=1.21.11 {
	@Invoker("explode")
	void justEndAnchor$explode(BlockState state, ServerLevel level, BlockPos pos);
	//?} else {
	/*@Invoker("explode")
	void justEndAnchor$explode(BlockState state, Level level, BlockPos pos);
	*///?}

}
