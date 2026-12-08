//? if forge {
/*package dev.svrt.domiirl.just_end_anchor.forge;

import dev.svrt.domiirl.just_end_anchor.EndAnchorMod;
import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlockEntities;
import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlocks;
import dev.svrt.domiirl.just_end_anchor.common.registry.ModItems;
//? if >=1.19.3 {
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
//?} else {
/^import net.minecraft.core.Registry;
^///?}
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
//? if >=1.19 {
import net.minecraftforge.registries.RegisterEvent;
//?} else {
/^import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.event.RegistryEvent;
^///?}

@Mod(EndAnchorMod.MOD_ID)
public class EndAnchorForge {

	//? if >=1.19 {
	public EndAnchorForge(FMLJavaModLoadingContext context) {
	//?} else {
	/^// Forge 40 only calls a no-argument mod constructor
	public EndAnchorForge() {
		FMLJavaModLoadingContext context = FMLJavaModLoadingContext.get();
	^///?}
		//? if >=1.21.9 {
		RegisterEvent.getBus(context.getModBusGroup()).addListener(EndAnchorForge::onRegister);
		BuildCreativeModeTabContentsEvent.BUS.addListener(EndAnchorForge::onBuildCreativeTab);
		//?} else if >=1.21.6 {
		/^RegisterEvent.getBus(context.getModBusGroup()).addListener(EndAnchorForge::onRegister);
		BuildCreativeModeTabContentsEvent.getBus(context.getModBusGroup()).addListener(EndAnchorForge::onBuildCreativeTab);
		^///?} else if >=1.19.3 {
		/^context.getModEventBus().addListener(EndAnchorForge::onRegister);
		context.getModEventBus().addListener(EndAnchorForge::onBuildCreativeTab);
		^///?} else if >=1.19 {
		/^// Before 1.19.3 the item picks its creative tab itself, see ModItems
		context.getModEventBus().addListener(EndAnchorForge::onRegister);
		^///?} else {
		/^// Before 1.19 every registry fires its own generic event
		context.getModEventBus().addGenericListener(Block.class, (RegistryEvent.Register<Block> event) -> ModBlocks.init());
		context.getModEventBus().addGenericListener(Item.class, (RegistryEvent.Register<Item> event) -> ModItems.init());
		context.getModEventBus().addGenericListener(BlockEntityType.class, (RegistryEvent.Register<BlockEntityType<?>> event) -> ModBlockEntities.init());
		^///?}

		// Forge has no client-only mod entrypoint; the call is only linked on the client, so the server never loads the renderer
		if (FMLEnvironment.dist == Dist.CLIENT) {
			EndAnchorForgeClient.init(context);
		}
	}

	//? if >=1.19 {
	// Vanilla registries only accept entries while their RegisterEvent runs
	private static void onRegister(RegisterEvent event) {
		if (event.getRegistryKey().equals(Registries.BLOCK)) {
			ModBlocks.init();
		} else if (event.getRegistryKey().equals(Registries.ITEM)) {
			ModItems.init();
		} else if (event.getRegistryKey().equals(Registries.BLOCK_ENTITY_TYPE)) {
			ModBlockEntities.init();
		}
	}
	//?}

	//? if >=1.19.3 {
	private static void onBuildCreativeTab(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey().equals(CreativeModeTabs.FUNCTIONAL_BLOCKS)) {
			event.accept(ModItems.END_ANCHOR);
		}
	}
	//?}

}
*///?}
