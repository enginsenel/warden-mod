package com.engin.silahmodu.client.mixin;

import com.engin.silahmodu.client.Nisan;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Dürbünle bakarken fare hızı da yakınlaştırma kadar yavaşlar. */
@Mixin(Entity.class)
public class EntityMixin {
	@ModifyVariable(method = "changeLookDirection", at = @At("HEAD"), argsOnly = true, ordinal = 0)
	private double silahmodu$x(double v) {
		return (Object) this instanceof ClientPlayerEntity ? v / Nisan.yakinlik() : v;
	}

	@ModifyVariable(method = "changeLookDirection", at = @At("HEAD"), argsOnly = true, ordinal = 1)
	private double silahmodu$y(double v) {
		return (Object) this instanceof ClientPlayerEntity ? v / Nisan.yakinlik() : v;
	}
}
