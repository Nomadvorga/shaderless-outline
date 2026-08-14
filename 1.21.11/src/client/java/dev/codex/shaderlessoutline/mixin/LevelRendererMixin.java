package dev.codex.shaderlessoutline.mixin;

import dev.codex.shaderlessoutline.OutlineConfig;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Set;

@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {
	@Redirect(
		method = "renderLevel",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ShaderManager;getPostChain(Lnet/minecraft/resources/Identifier;Ljava/util/Set;)Lnet/minecraft/client/renderer/PostChain;")
	)
	private PostChain shaderlessOutline$replaceVanillaOutline(ShaderManager manager, Identifier original, Set<Identifier> targets) {
		Identifier replacement = Identifier.fromNamespaceAndPath(
			"shaderless_outline", "entity_outline_" + OutlineConfig.get().postEffectSuffix()
		);
		return manager.getPostChain(replacement, targets);
	}
}
