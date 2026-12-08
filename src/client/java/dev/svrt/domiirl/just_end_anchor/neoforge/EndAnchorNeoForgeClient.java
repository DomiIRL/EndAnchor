//? if neoforge {
/*package dev.svrt.domiirl.just_end_anchor.neoforge;

import dev.svrt.domiirl.just_end_anchor.client.renderer.EndAnchorBlockEntityRenderer;
import dev.svrt.domiirl.just_end_anchor.common.registry.ModBlockEntities;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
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
		modBus.addListener(EntityRenderersEvent.RegisterRenderers.class, event ->
			event.registerBlockEntityRenderer(ModBlockEntities.END_ANCHOR, EndAnchorBlockEntityRenderer::new));
	}

}
*///?}
