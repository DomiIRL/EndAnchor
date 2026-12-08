package dev.svrt.domiirl.just_end_anchor;

import net.minecraft.resources.Identifier;

public final class EndAnchorMod {

	public static final String MOD_ID = "just_end_anchor";

	private EndAnchorMod() {
	}

	public static Identifier id(String path) {
		//? if >=1.21 {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
		//?} else {
		/*return new Identifier(MOD_ID, path);
		*///?}
	}

}
