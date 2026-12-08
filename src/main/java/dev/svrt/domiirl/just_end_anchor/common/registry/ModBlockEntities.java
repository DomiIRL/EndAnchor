package dev.svrt.domiirl.just_end_anchor.common.registry;

import dev.svrt.domiirl.just_end_anchor.EndAnchorMod;
import dev.svrt.domiirl.just_end_anchor.common.entities.EndAnchorBlockEntity;
import dev.svrt.domiirl.just_end_anchor.platform.Platform;
import net.minecraft.core.Registry;
//? if >=1.19.3 {
import net.minecraft.core.registries.BuiltInRegistries;
//?}
import net.minecraft.world.level.block.entity.BlockEntityType;
//? if fabric {
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
//?} else if >=1.21.2 {
/*import java.util.Set;
*///?}

public class ModBlockEntities {

	public static BlockEntityType<EndAnchorBlockEntity> END_ANCHOR;

	public static void init() {
		//? if fabric {
		BlockEntityType<EndAnchorBlockEntity> type = FabricBlockEntityTypeBuilder.create(EndAnchorBlockEntity::new, ModBlocks.END_ANCHOR).build();
		//?} else if >=1.21.2 {
		/*BlockEntityType<EndAnchorBlockEntity> type = new BlockEntityType<>(EndAnchorBlockEntity::new, Set.of(ModBlocks.END_ANCHOR));
		*///?} else {
		/*BlockEntityType<EndAnchorBlockEntity> type = BlockEntityType.Builder.of(EndAnchorBlockEntity::new, ModBlocks.END_ANCHOR).build(null);
		*///?}
		END_ANCHOR = Platform.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, EndAnchorMod.id("end_anchor"), type);
	}

}
