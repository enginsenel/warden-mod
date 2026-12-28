package com.engin.silahmodu.client.mixin;

import com.engin.silahmodu.client.Nisan;
import com.engin.silahmodu.item.SilahItem;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Nişan alınca silah ortaya gelir, ateş edince geri teper; dürbünde silah gizlenir. */
@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {
	@Inject(method = "renderFirstPersonItem", at = @At("HEAD"), cancellable = true)
	private void silahmodu$gizle(AbstractClientPlayerEntity player, float tickProgress, float pitch, Hand hand,
			float swingProgress, ItemStack item, float equipProgress, MatrixStack matrices,
			OrderedRenderCommandQueue queue, int light, CallbackInfo ci) {
		if (Nisan.durbunde()) {
			ci.cancel();
		}
	}

	@Inject(method = "renderFirstPersonItem", at = @At(value = "INVOKE",
			target = "Lnet/minecraft/client/util/math/MatrixStack;push()V", ordinal = 0, shift = At.Shift.AFTER))
	private void silahmodu$konum(AbstractClientPlayerEntity player, float tickProgress, float pitch, Hand hand,
			float swingProgress, ItemStack item, float equipProgress, MatrixStack matrices,
			OrderedRenderCommandQueue queue, int light, CallbackInfo ci) {
		if (hand != Hand.MAIN_HAND || !(item.getItem() instanceof SilahItem)) {
			return;
		}
		float n = Nisan.oran(tickProgress);
		float t = Nisan.tepme(tickProgress);
		float s = player.getMainArm() == Arm.RIGHT ? 1f : -1f;
		matrices.translate(-0.591f * s * n, Nisan.yukselt() * n, -0.05f * n + t * 0.05f);
		matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(t * 1.6f));
	}
}
