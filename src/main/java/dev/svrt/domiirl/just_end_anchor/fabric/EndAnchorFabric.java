//? if fabric {
package dev.svrt.domiirl.just_end_anchor.fabric;

import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlockEntities;
import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlocks;
import dev.svrt.domiirl.just_end_anchor.common.registry.ModItems;
import net.fabricmc.api.ModInitializer;
//? if >=26.1 {
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
//?} else if >=1.19.3 {
/*import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
*///?}
//? if >=1.19.3 {
import net.minecraft.world.item.CreativeModeTabs;
//?}

public class EndAnchorFabric implements ModInitializer {

	@Override
	public void onInitialize() {
		ModBlocks.init();
		ModItems.init();
		ModBlockEntities.init();

		// Before 1.19.3 the item picks its tab itself, see ModItems
		//? if >=1.19.3 {
		//? if >=26.1 {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> output.accept(ModItems.END_ANCHOR));
		//?} else {
		/*ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> output.accept(ModItems.END_ANCHOR));
		*///?}
		//?}
	}

}
//?}
