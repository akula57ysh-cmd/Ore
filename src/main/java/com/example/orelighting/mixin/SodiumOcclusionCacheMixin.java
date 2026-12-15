package com.example.orelighting.mixin;

import com.example.orelighting.OreLightingMod;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockOcclusionCache", remap = false)
public class SodiumOcclusionCacheMixin {
	@Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
	private void orelighting$shouldDrawSide(BlockState state, BlockView view, BlockPos pos,
			Direction facing, CallbackInfoReturnable<Boolean> cir) {
		if (OreLightingMod.enabled) {
			cir.setReturnValue(OreLightingMod.isTarget(state.getBlock()));
		}
	}
}
