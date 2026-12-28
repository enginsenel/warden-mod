package com.engin.silahmodu.client.mixin;

import com.engin.silahmodu.client.Nisan;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
	@Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
	private void silahmodu$zoom(Camera camera, float tickProgress, boolean changingFov, CallbackInfoReturnable<Float> cir) {
		if (changingFov) {
			float z = Nisan.yakinlik(tickProgress);
			if (z > 1.001f) {
				cir.setReturnValue(cir.getReturnValueF() / z);
			}
		}
	}
}
