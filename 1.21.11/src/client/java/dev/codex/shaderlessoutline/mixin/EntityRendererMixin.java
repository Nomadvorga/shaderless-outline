package dev.codex.shaderlessoutline.mixin;

import dev.codex.shaderlessoutline.OutlineConfig;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {
	@Inject(method = "extractRenderState", at = @At("TAIL"))
	private void shaderlessOutline$useConfiguredColor(
		Entity entity, EntityRenderState state, float partialTick, CallbackInfo ci
	) {
		if (state.outlineColor != 0) {
			OutlineConfig.Data cfg = OutlineConfig.get();
			state.outlineColor = 0xFF000000 | cfg.red << 16 | cfg.green << 8 | cfg.blue;
		}
	}
}
