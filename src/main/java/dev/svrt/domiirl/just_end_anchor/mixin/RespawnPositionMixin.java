package dev.svrt.domiirl.just_end_anchor.mixin;

import dev.svrt.domiirl.just_end_anchor.common.blocks.EndAnchorBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
//? if >=1.21 {
import net.minecraft.server.level.ServerPlayer;
//?} else {
/*import net.minecraft.world.entity.player.Player;
*///?}
//? if <1.21.11 {
/*import net.minecraft.world.level.Level;
*///?}
import net.minecraft.world.level.block.RespawnAnchorBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// The respawn search treats the End Anchor as the respawn anchor it extends, which vanilla refuses in the End.
// Saying yes there for an End Anchor lets vanilla do the rest: the charge check, the stand-up position and the
// used charge. Only a respawn after death uses it; leaving the End through its exit portal does not.
//? if >=1.21 {
@Mixin(ServerPlayer.class)
//?} else {
/*@Mixin(Player.class)
*///?}
public abstract class RespawnPositionMixin {

	//? if >=1.21.11 {
	@Redirect(method = "findRespawnAndUseSpawnBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/RespawnAnchorBlock;canSetSpawn(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;)Z"))
	private static boolean justEndAnchor$canSetSpawn(ServerLevel level, BlockPos pos, ServerLevel respawnLevel, ServerPlayer.RespawnConfig config, boolean useCharge) {
		return RespawnAnchorBlock.canSetSpawn(level, pos) || useCharge && EndAnchorBlock.worksAt(level, pos);
	}
	//?} else if >=1.21.5 {
	/*@Redirect(method = "findRespawnAndUseSpawnBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/RespawnAnchorBlock;canSetSpawn(Lnet/minecraft/world/level/Level;)Z"))
	private static boolean justEndAnchor$canSetSpawn(Level level, ServerLevel respawnLevel, ServerPlayer.RespawnConfig config, boolean useCharge) {
		//? if >=1.21.9 {
		BlockPos pos = config.respawnData().pos();
		//?} else {
		/^BlockPos pos = config.pos();
		^///?}
		return RespawnAnchorBlock.canSetSpawn(level) || useCharge && EndAnchorBlock.worksAt(level, pos);
	}
	*///?} else if >=1.21 {
	/*@Redirect(method = "findRespawnAndUseSpawnBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/RespawnAnchorBlock;canSetSpawn(Lnet/minecraft/world/level/Level;)Z"))
	private static boolean justEndAnchor$canSetSpawn(Level level, ServerLevel respawnLevel, BlockPos pos, float angle, boolean forced, boolean flag) {
		// The last parameter says the player is alive (returning from the End) before 1.21.2, that a charge is used after
		//? if >=1.21.2 {
		boolean useCharge = flag;
		//?} else {
		/^boolean useCharge = !flag;
		^///?}
		return RespawnAnchorBlock.canSetSpawn(level) || useCharge && EndAnchorBlock.worksAt(level, pos);
	}
	*///?} else {
	/*@Redirect(method = "findRespawnPositionAndUseSpawnBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/RespawnAnchorBlock;canSetSpawn(Lnet/minecraft/world/level/Level;)Z"))
	private static boolean justEndAnchor$canSetSpawn(Level level, ServerLevel respawnLevel, BlockPos pos, float angle, boolean forced, boolean alive) {
		return RespawnAnchorBlock.canSetSpawn(level) || !alive && EndAnchorBlock.worksAt(level, pos);
	}
	*///?}

}
