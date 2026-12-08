//? if neoforge {
/*package dev.svrt.domiirl.just_end_anchor.neoforge;

import dev.svrt.domiirl.just_end_anchor.EndAnchorMod;
import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlockEntities;
import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlocks;
import dev.svrt.domiirl.just_end_anchor.common.registry.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
//? if <1.20.5 {
/^import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
^///?}

@Mod(EndAnchorMod.MOD_ID)
public class EndAnchorNeoForge {

	public EndAnchorNeoForge(IEventBus modBus) {
		// Vanilla registries only accept entries while their RegisterEvent runs
		modBus.addListener(RegisterEvent.class, event -> {
			if (event.getRegistryKey().equals(Registries.BLOCK)) {
				ModBlocks.init();
			} else if (event.getRegistryKey().equals(Registries.ITEM)) {
				ModItems.init();
			} else if (event.getRegistryKey().equals(Registries.BLOCK_ENTITY_TYPE)) {
				ModBlockEntities.init();
			}
		});

		modBus.addListener(BuildCreativeModeTabContentsEvent.class, event -> {
			if (event.getTabKey().equals(CreativeModeTabs.FUNCTIONAL_BLOCKS)) {
				event.accept(ModItems.END_ANCHOR);
			}
		});

		//? if <1.20.5 {
		/^if (FMLEnvironment.dist == Dist.CLIENT) {
			EndAnchorNeoForgeClient.init(modBus);
		}
		^///?}
	}

}
*///?}
