package com.bva.wardenmod.client;

import com.bva.wardenmod.entity.WardenOkuEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.ProjectileEntityRenderer;
import net.minecraft.client.render.entity.state.ProjectileEntityRenderState;
import net.minecraft.util.Identifier;

public class WardenOkuRenderer extends ProjectileEntityRenderer<WardenOkuEntity, ProjectileEntityRenderState> {
	private static final Identifier TEXTURE = Identifier.ofVanilla("textures/entity/projectiles/arrow.png");

	public WardenOkuRenderer(EntityRendererFactory.Context context) {
		super(context);
	}

	@Override
	protected Identifier getTexture(ProjectileEntityRenderState state) {
		return TEXTURE;
	}

	@Override
	public ProjectileEntityRenderState createRenderState() {
		return new ProjectileEntityRenderState();
	}
}
