package com.bva.wardenmod.client;

import net.minecraft.client.render.entity.CreeperEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.state.CreeperEntityRenderState;
import net.minecraft.util.Identifier;

/** Creeper modelini mavi dokuyla çizer. */
public class MaviCreeperRenderer extends CreeperEntityRenderer {
	private static final Identifier TEXTURE = Identifier.of("wardenmod", "textures/entity/mavi_creeper.png");

	public MaviCreeperRenderer(EntityRendererFactory.Context context) {
		super(context);
	}

	@Override
	public Identifier getTexture(CreeperEntityRenderState state) {
		return TEXTURE;
	}
}
