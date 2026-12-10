//? if forge {
/*package dev.svrt.domiirl.just_end_anchor.forge;

import dev.svrt.domiirl.just_end_anchor.client.renderer.EndAnchorBlockEntityRenderer;
//? if >=26.4 {
/^import dev.svrt.domiirl.just_end_anchor.EndAnchorMod;
import dev.svrt.domiirl.just_end_anchor.common.entities.EndAnchorBlockEntity;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
^///?} else {
import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlockEntities;
import net.minecraftforge.client.event.EntityRenderersEvent;
//?}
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
		//? if >=26.4 {
		/^// Block entity renderers are a client registry keyed by the block entity type's id. Forge 67 neither wraps the
		// client registries nor fires RegisterEvent for them, and ClientBootstrap froze them before mods load.
		MappedRegistry<BlockEntityRendererProvider<?, ?>> renderers = (MappedRegistry<BlockEntityRendererProvider<?, ?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER;
		BlockEntityRendererProvider<EndAnchorBlockEntity, EndAnchorBlockEntityRenderer.State> renderer = EndAnchorBlockEntityRenderer::new;
		renderers.unfreeze();
		Registry.register(renderers, EndAnchorMod.id("end_anchor"), renderer);
		renderers.freeze();
		^///?} else if >=26.1 {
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

	//? if <26.4 {
	private static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerBlockEntityRenderer(ModBlockEntities.END_ANCHOR, EndAnchorBlockEntityRenderer::new);
	}
	//?}

}
*///?}
