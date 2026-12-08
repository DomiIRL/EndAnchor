package dev.svrt.domiirl.just_end_anchor.common.registry;

import dev.svrt.domiirl.just_end_anchor.EndAnchorMod;
import dev.svrt.domiirl.just_end_anchor.common.blocks.EndAnchorBlock;
import dev.svrt.domiirl.just_end_anchor.platform.Platform;
import net.minecraft.core.Registry;
//? if >=1.19.3 {
import net.minecraft.core.registries.BuiltInRegistries;
//?}
//? if >=1.21.2 {
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
//?}
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
//? if >=1.20 {
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
//?} else {
/*import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
*///?}

public class ModBlocks {

	public static Block END_ANCHOR;

	public static void init() {
		//? if >=1.20 {
		BlockBehaviour.Properties properties = BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_BLACK)
			.instrument(NoteBlockInstrument.BASEDRUM);
		//?} else {
		/*BlockBehaviour.Properties properties = BlockBehaviour.Properties.of(Material.STONE, MaterialColor.COLOR_BLACK);
		*///?}
		properties = properties
			.requiresCorrectToolForDrops()
			.strength(50.0f, 1200.0f)
			.lightLevel(blockState -> RespawnAnchorBlock.getScaledChargeLevel(blockState, 15));

		//? if >=1.21.2 {
		properties.setId(ResourceKey.create(Registries.BLOCK, EndAnchorMod.id("end_anchor")));
		//?}
		END_ANCHOR = Platform.register(BuiltInRegistries.BLOCK, EndAnchorMod.id("end_anchor"), new EndAnchorBlock(properties));
	}

}
