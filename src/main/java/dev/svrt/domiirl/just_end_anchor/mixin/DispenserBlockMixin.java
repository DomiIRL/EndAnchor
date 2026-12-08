//? if >=26.4 {
/*package dev.svrt.domiirl.just_end_anchor.mixin;

import dev.svrt.domiirl.just_end_anchor.common.blocks.EndAnchorDispenseBehavior;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.DispenserBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.stream.Stream;

// Registered only from 26.4 by MixinPlugin: the ender pearl has no dispense behaviour component, so the
// End Anchor charge goes in front of whatever the item's own list is
@Mixin(DispenserBlock.class)
public abstract class DispenserBlockMixin {

	@Inject(method = "getDispenseMethods", at = @At("RETURN"), cancellable = true)
	private void justEndAnchor$chargeEndAnchor(ServerLevel level, ItemStack itemStack, CallbackInfoReturnable<List<DispenseBehavior>> cir) {
		if (itemStack.is(Items.ENDER_PEARL)) {
			cir.setReturnValue(Stream.concat(Stream.of(EndAnchorDispenseBehavior.INSTANCE), cir.getReturnValue().stream()).toList());
		}
	}

}
*///?}
