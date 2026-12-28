package com.engin.silahmodu.cete;

import com.engin.silahmodu.item.Silah;
import com.engin.silahmodu.item.SilahItem;
import com.engin.silahmodu.savas.Ates;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

import java.util.EnumSet;

/** Hedefe yaklaş, görünce sağa sola kayarak kısa seriler hâlinde ateş et. */
public class SilahliSaldiriGoal extends Goal {
	private final CeteUyesi uye;
	private int gorme;
	private int bekle;
	private int seri;
	private int yanSure;
	private float yan = 0.5f;

	public SilahliSaldiriGoal(CeteUyesi uye) {
		this.uye = uye;
		this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
	}

	private Silah silah() {
		return uye.getMainHandStack().getItem() instanceof SilahItem i ? i.silah : null;
	}

	@Override
	public boolean canStart() {
		LivingEntity h = uye.getTarget();
		return h != null && h.isAlive() && silah() != null;
	}

	@Override
	public boolean shouldRunEveryTick() {
		return true;
	}

	@Override
	public void start() {
		uye.setAttacking(true);
		bekle = 25 + uye.getRandom().nextInt(25);
	}

	@Override
	public void stop() {
		uye.setAttacking(false);
		uye.getNavigation().stop();
		gorme = 0;
		seri = 0;
	}

	private static double menzil(Silah s) {
		if (s.mod == Silah.Mod.ALEV) {
			return 7;
		}
		return switch (s.tur) {
			case POMPALI -> 11;
			case TABANCA, SMG -> 18;
			case NISANCI -> 38;
			default -> 26;
		};
	}

	@Override
	public void tick() {
		LivingEntity h = uye.getTarget();
		Silah s = silah();
		if (h == null || s == null || !(uye.getEntityWorld() instanceof ServerWorld w)) {
			return;
		}
		boolean gorur = uye.getVisibilityCache().canSee(h);
		gorme = gorur ? gorme + 1 : 0;
		double uzak = uye.distanceTo(h);
		double m = menzil(s);
		uye.getLookControl().lookAt(h, 30f, 30f);
		if (!gorur || uzak > m) {
			if (uye.age % 10 == 0 || uye.getNavigation().isIdle()) {
				uye.getNavigation().startMovingTo(h, 1.15);
			}
		} else {
			uye.getNavigation().stop();
			if (--yanSure <= 0) {
				yanSure = 20 + uye.getRandom().nextInt(30);
				yan = (uye.getRandom().nextBoolean() ? 1 : -1) * (0.3f + uye.getRandom().nextFloat() * 0.3f);
			}
			float ileri = uzak > m * 0.75 ? 0.4f : uzak < m * 0.3 ? -0.4f : 0f;
			uye.getMoveControl().strafeTo(ileri, yan);
			uye.lookAtEntity(h, 30f, 30f);
		}
		if (bekle > 0) {
			bekle--;
			return;
		}
		if (gorme < 8 || uzak > m * 1.2) {
			return;
		}
		if (seri <= 0) {
			seri = s.mod == Silah.Mod.ALEV ? 10 : s.otomatik ? 3 + uye.getRandom().nextInt(4) : s.tur == Silah.Tur.TABANCA ? 2 : 1;
		}
		// oyuncuya kaçma şansı veren sapma
		float sapma = (s.tur == Silah.Tur.NISANCI ? 4f : s.tur == Silah.Tur.POMPALI ? 10f : 10f) * (uye.reisMi() ? 0.75f : 1f);
		Vec3d hedef = new Vec3d(h.getX(), h.getBodyY(0.6), h.getZ());
		if (s.mod == Silah.Mod.BOMBA) {
			hedef = hedef.add(0, uzak * uzak * 0.011, 0);
		}
		Vec3d yon = hedef.subtract(uye.getEyePos()).normalize();
		Ates.atesEt(w, uye, s, yon, sapma, 0.28f, uye.reisMi() ? 5f : 4f);
		if (--seri > 0) {
			bekle = Math.max(1, s.bekleme - 1);
		} else {
			bekle = Math.max(35, s.bekleme) + uye.getRandom().nextInt(35) + (s.tur == Silah.Tur.NISANCI || s.tur == Silah.Tur.AGIR ? 30 : 0);
		}
	}
}
