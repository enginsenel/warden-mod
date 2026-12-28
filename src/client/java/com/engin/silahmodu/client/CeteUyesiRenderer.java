package com.engin.silahmodu.client;

import com.engin.silahmodu.SilahModu;
import com.engin.silahmodu.cete.CeteUyesi;
import com.engin.silahmodu.item.SilahItem;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;

public class CeteUyesiRenderer extends BipedEntityRenderer<CeteUyesi, CeteUyesiRenderer.Durum, BipedEntityModel<CeteUyesiRenderer.Durum>> {
	public static final EntityModelLayer KATMAN = new EntityModelLayer(SilahModu.id("cete_uyesi"), "main");

	public static class Durum extends BipedEntityRenderState {
		public Identifier doku = SilahModu.id("textures/entity/kizil_kurtlar_0.png");
	}

	public CeteUyesiRenderer(EntityRendererFactory.Context ctx) {
		super(ctx, new BipedEntityModel<>(ctx.getPart(KATMAN)), 0.5f);
	}

	public static TexturedModelData model() {
		return TexturedModelData.of(BipedEntityModel.getModelData(Dilation.NONE, 0f), 64, 64);
	}

	@Override
	public Durum createRenderState() {
		return new Durum();
	}

	@Override
	public void updateRenderState(CeteUyesi e, Durum d, float tickProgress) {
		super.updateRenderState(e, d, tickProgress);
		d.doku = SilahModu.id("textures/entity/" + e.cete().doku + "_" + e.gorunum() + ".png");
	}

	@Override
	protected BipedEntityModel.ArmPose getArmPose(CeteUyesi e, Arm arm) {
		if (arm == e.getMainArm() && e.isAttacking() && e.getMainHandStack().getItem() instanceof SilahItem) {
			return BipedEntityModel.ArmPose.CROSSBOW_HOLD;
		}
		return super.getArmPose(e, arm);
	}

	@Override
	public Identifier getTexture(Durum d) {
		return d.doku;
	}
}
