package com.bva.wardenmod.client;

import com.bva.wardenmod.WardenMod;
import net.minecraft.client.render.entity.CowEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.PigEntityRenderer;
import net.minecraft.client.render.entity.SheepEntityRenderer;
import net.minecraft.client.render.entity.state.CowEntityRenderState;
import net.minecraft.client.render.entity.state.PigEntityRenderState;
import net.minecraft.client.render.entity.state.SheepEntityRenderState;
import net.minecraft.util.Identifier;

/** Vanilla hayvan modellerini Warden dokularıyla çizer. */
public final class WardenHayvanRenderers {
	private WardenHayvanRenderers() {
	}

	public static class Inek extends CowEntityRenderer {
		private static final Identifier TEXTURE = WardenMod.id("textures/entity/warden_inek.png");

		public Inek(EntityRendererFactory.Context context) {
			super(context);
		}

		@Override
		public Identifier getTexture(CowEntityRenderState state) {
			return TEXTURE;
		}
	}

	public static class Domuz extends PigEntityRenderer {
		private static final Identifier TEXTURE = WardenMod.id("textures/entity/warden_domuz.png");

		public Domuz(EntityRendererFactory.Context context) {
			super(context);
		}

		@Override
		public Identifier getTexture(PigEntityRenderState state) {
			return TEXTURE;
		}
	}

	public static class Koyun extends SheepEntityRenderer {
		private static final Identifier TEXTURE = WardenMod.id("textures/entity/warden_koyun.png");

		public Koyun(EntityRendererFactory.Context context) {
			super(context);
		}

		@Override
		public Identifier getTexture(SheepEntityRenderState state) {
			return TEXTURE;
		}
	}
}
