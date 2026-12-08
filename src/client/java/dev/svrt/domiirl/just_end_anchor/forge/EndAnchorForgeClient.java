//? if forge {
/*package dev.svrt.domiirl.just_end_anchor.forge;

import dev.svrt.domiirl.just_end_anchor.client.renderer.EndAnchorBlockEntityRenderer;
import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlockEntities;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
//? if <1.19 {
/^import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlocks;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
^///?}

public final class EndAnchorForgeClient {

	private EndAnchorForgeClient() {
	}

	static void init(FMLJavaModLoadingContext context) {
		//? if >=26.1 {
		EntityRenderersEvent.RegisterRenderers.BUS.addListener(EndAnchorForgeClient::onRegisterRenderers);
		//?} else if >=1.21.6 {
		/^EntityRenderersEvent.RegisterRenderers.getBus(context.getModBusGroup()).addListener(EndAnchorForgeClient::onRegisterRenderers);
		^///?} else {
		/^context.getModEventBus().addListener(EndAnchorForgeClient::onRegisterRenderers);
		^///?}
		//? if <1.19 {
		/^// From 1.19 the block models name their render type
		context.getModEventBus().addListener((FMLClientSetupEvent event) -> ItemBlockRenderTypes.setRenderLayer(ModBlocks.END_ANCHOR, RenderType.cutout()));
		^///?}
	}

	private static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerBlockEntityRenderer(ModBlockEntities.END_ANCHOR, EndAnchorBlockEntityRenderer::new);
	}

}
*///?}
