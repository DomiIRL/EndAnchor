//? if neoforge {
/*package dev.svrt.domiirl.just_end_anchor.neoforge;

import dev.svrt.domiirl.just_end_anchor.client.renderer.EndAnchorBlockEntityRenderer;
import net.neoforged.bus.api.IEventBus;
//? if >=26.4 {
/^import dev.svrt.domiirl.just_end_anchor.common.entities.EndAnchorBlockEntity;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.neoforged.neoforge.registries.RegisterEvent;
^///?} else {
import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlockEntities;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
//?}
//? if >=1.20.5 {
import dev.svrt.domiirl.just_end_anchor.EndAnchorMod;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
//?}

//? if >=1.20.5 {
@Mod(value = EndAnchorMod.MOD_ID, dist = Dist.CLIENT)
public class EndAnchorNeoForgeClient {

	public EndAnchorNeoForgeClient(IEventBus modBus) {
		init(modBus);
	}
//?} else {
/^// Before 20.5 there are no client-only mod entrypoints, so the common one calls this on the client
public final class EndAnchorNeoForgeClient {

	private EndAnchorNeoForgeClient() {
	}
^///?}

	static void init(IEventBus modBus) {
		//? if >=26.4 {
		/^// Block entity renderers are a client registry keyed by the block entity type's id
		modBus.addListener(RegisterEvent.class, event -> event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, EndAnchorMod.id("end_anchor"),
			() -> (BlockEntityRendererProvider<EndAnchorBlockEntity, EndAnchorBlockEntityRenderer.State>) EndAnchorBlockEntityRenderer::new));
		^///?} else {
		modBus.addListener(EntityRenderersEvent.RegisterRenderers.class, event ->
			event.registerBlockEntityRenderer(ModBlockEntities.END_ANCHOR, EndAnchorBlockEntityRenderer::new));
		//?}
	}

}
*///?}
