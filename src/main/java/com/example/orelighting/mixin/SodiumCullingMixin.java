package com.example.orelighting.mixin;

import com.example.orelighting.OreLightingMod;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.render.chunk.RenderSectionManager", remap = false)
public class SodiumCullingMixin {
	@Inject(method = "shouldUseOcclusionCulling", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
	private void orelighting$noCaveCulling(Camera camera, boolean spectator, CallbackInfoReturnable<Boolean> cir) {
		if (OreLightingMod.enabled) {
			cir.setReturnValue(false);
		}
	}
}
