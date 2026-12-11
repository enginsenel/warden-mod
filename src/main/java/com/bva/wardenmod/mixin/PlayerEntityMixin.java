package com.bva.wardenmod.mixin;

import com.bva.wardenmod.item.ModItems;
import com.bva.wardenmod.world.PortalHelper;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** BVA Diyarı'nda Warden Çapası her bloğu süper hızlı kazar ve her bloğu düşürür. */
@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
	private boolean wardenmod$capaAktif() {
		PlayerEntity self = (PlayerEntity) (Object) this;
		return self.getEntityWorld().getRegistryKey().equals(PortalHelper.BVA_DIYARI)
				&& self.getMainHandStack().isOf(ModItems.WARDEN_CAPASI);
	}

	@Inject(method = "getBlockBreakingSpeed", at = @At("RETURN"), cancellable = true)
	private void wardenmod$capaHizi(BlockState state, CallbackInfoReturnable<Float> cir) {
		if (wardenmod$capaAktif()) {
			float speed = cir.getReturnValue();
			cir.setReturnValue(Math.max(speed, 11.0f) * 3.0f);
		}
	}

	@Inject(method = "canHarvest", at = @At("HEAD"), cancellable = true)
	private void wardenmod$capaHerSeyiKazar(BlockState state, CallbackInfoReturnable<Boolean> cir) {
		if (wardenmod$capaAktif()) {
			cir.setReturnValue(true);
		}
	}
}
