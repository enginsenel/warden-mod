package com.bva.wardenmod.client;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.WardenEntityRenderer;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.util.Identifier;

/** Normal warden modelini kendi dokumuzla çizer (Beyaz Warden ve Warden Ruhu). */
public class BeyazWardenRenderer extends WardenEntityRenderer {
	private final Identifier texture;

	public BeyazWardenRenderer(EntityRendererFactory.Context context, Identifier texture) {
		super(context);
		this.texture = texture;
	}

	@Override
	public Identifier getTexture(WardenEntity entity) {
		return texture;
	}
}
