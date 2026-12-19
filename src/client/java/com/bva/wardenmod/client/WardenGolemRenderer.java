package com.bva.wardenmod.client;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.IronGolemEntityRenderer;
import net.minecraft.client.render.entity.state.IronGolemEntityRenderState;
import net.minecraft.util.Identifier;

/** Demir golem modelini sculk renkli Warden Golem dokusuyla çizer. */
public class WardenGolemRenderer extends IronGolemEntityRenderer {
	private static final Identifier TEXTURE = Identifier.of("wardenmod", "textures/entity/warden_golem.png");

	public WardenGolemRenderer(EntityRendererFactory.Context context) {
		super(context);
	}

	@Override
	public Identifier getTexture(IronGolemEntityRenderState state) {
		return TEXTURE;
	}
}
