package com.example.orelighting.mixin;

import com.example.orelighting.OreLightingMod;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public class BlockMixin {
	@Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true)
	private static void orelighting$shouldDrawSide(BlockState state, BlockState otherState,
			Direction side, CallbackInfoReturnable<Boolean> cir) {
		if (OreLightingMod.enabled) {
			cir.setReturnValue(OreLightingMod.isTarget(state.getBlock()));
		}
	}
}
