//? if fabric {
package dev.svrt.domiirl.just_end_anchor.fabric;

import dev.svrt.domiirl.just_end_anchor.client.renderer.EndAnchorBlockEntityRenderer;
import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlockEntities;
import net.fabricmc.api.ClientModInitializer;
//? if >=1.21.6 && <26.1 {
/*import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlocks;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
*///?} else if <1.21.6 {
/*import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlocks;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.RenderType;
*///?}
//? if >=26.4 {
/*import dev.svrt.domiirl.just_end_anchor.EndAnchorMod;
import dev.svrt.domiirl.just_end_anchor.common.entities.EndAnchorBlockEntity;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Registry;
*///?} else if >=1.19 {
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
//?} else {
/*import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
*///?}

public class EndAnchorFabricClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		// The top texture's window is transparent; from 26.1 the game picks the layer from the textures itself
		//? if >=1.21.6 && <26.1 {
		/*BlockRenderLayerMap.putBlocks(ChunkSectionLayer.CUTOUT, ModBlocks.END_ANCHOR);
		*///?} else if <1.21.6 {
		/*BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.END_ANCHOR, RenderType.cutout());
		*///?}
		//? if >=26.4 {
		/*BlockEntityRendererProvider<EndAnchorBlockEntity, EndAnchorBlockEntityRenderer.State> renderer = EndAnchorBlockEntityRenderer::new;
		Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, EndAnchorMod.id("end_anchor"), renderer);
		*///?} else if >=1.19 {
		BlockEntityRenderers.register(ModBlockEntities.END_ANCHOR, EndAnchorBlockEntityRenderer::new);
		//?} else {
		/*BlockEntityRendererRegistry.register(ModBlockEntities.END_ANCHOR, EndAnchorBlockEntityRenderer::new);
		*///?}
	}

}
//?}
