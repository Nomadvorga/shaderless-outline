package dev.codex.shaderlessoutline.mixin;

import dev.codex.shaderlessoutline.OutlineConfig;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import org.spongepowered.asm.mixin.injection.Redirect;
import java.util.Set;

@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {
	@Redirect(
		method = "renderEntities",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/OutlineBufferSource;setColor(IIII)V")
	)
	private void shaderlessOutline$useConfiguredColor(OutlineBufferSource outline, int red, int green, int blue, int alpha) {
		OutlineConfig.Data cfg = OutlineConfig.get();
		outline.setColor(cfg.red, cfg.green, cfg.blue, 255);
	}

	@Redirect(
		method = "renderLevel",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ShaderManager;getPostChain(Lnet/minecraft/resources/ResourceLocation;Ljava/util/Set;)Lnet/minecraft/client/renderer/PostChain;")
	)
	private PostChain shaderlessOutline$replaceVanillaOutline(
		ShaderManager manager, ResourceLocation original, Set<ResourceLocation> targets
	) {
		ResourceLocation replacement = ResourceLocation.fromNamespaceAndPath(
			"shaderless_outline", "entity_outline_" + OutlineConfig.get().postEffectSuffix()
		);
		return manager.getPostChain(replacement, targets);
	}
}
