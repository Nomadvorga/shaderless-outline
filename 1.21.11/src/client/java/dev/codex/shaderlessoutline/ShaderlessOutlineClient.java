package dev.codex.shaderlessoutline;

import net.fabricmc.api.ClientModInitializer;

public final class ShaderlessOutlineClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		OutlineConfig.load();
	}
}
