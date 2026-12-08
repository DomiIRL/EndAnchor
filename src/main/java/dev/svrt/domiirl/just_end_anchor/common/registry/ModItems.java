package dev.svrt.domiirl.just_end_anchor.common.registry;

import dev.svrt.domiirl.just_end_anchor.EndAnchorMod;
import dev.svrt.domiirl.just_end_anchor.platform.Platform;
import net.minecraft.core.Registry;
//? if >=1.19.3 {
import net.minecraft.core.registries.BuiltInRegistries;
//?} else {
/*import net.minecraft.world.item.CreativeModeTab;
*///?}
//? if >=1.21.2 {
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
//?}
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

public class ModItems {

	public static Item END_ANCHOR;

	public static void init() {
		//? if >=1.21.2 {
		Item.Properties properties = new Item.Properties()
			.setId(ResourceKey.create(Registries.ITEM, EndAnchorMod.id("end_anchor")))
			.useBlockDescriptionPrefix();
		//?} else if >=1.19.3 {
		/*Item.Properties properties = new Item.Properties();
		*///?} else {
		/*// Creative tabs were picked on the item until 1.19.3
		Item.Properties properties = new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS);
		*///?}
		END_ANCHOR = Platform.register(BuiltInRegistries.ITEM, EndAnchorMod.id("end_anchor"), new BlockItem(ModBlocks.END_ANCHOR, properties));
	}

}
