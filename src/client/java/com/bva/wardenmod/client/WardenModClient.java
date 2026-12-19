package com.bva.wardenmod.client;

import com.bva.wardenmod.WardenMod;
import com.bva.wardenmod.block.ModBlocks;
import com.bva.wardenmod.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.entity.passive.PigEntity;
import net.minecraft.entity.passive.SheepEntity;

public class WardenModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.<WardenEntity>register(ModEntities.BEYAZ_WARDEN,
				ctx -> new BeyazWardenRenderer(ctx, WardenMod.id("textures/entity/beyaz_warden.png")));
		EntityRendererRegistry.<WardenEntity>register(ModEntities.WARDEN_RUHU,
				ctx -> new BeyazWardenRenderer(ctx, WardenMod.id("textures/entity/warden_ruhu.png")));
		EntityRendererRegistry.<WardenEntity>register(ModEntities.KIRMIZI_WARDEN,
				ctx -> new BeyazWardenRenderer(ctx, WardenMod.id("textures/entity/kirmizi_warden.png")));
		EntityRendererRegistry.<IronGolemEntity>register(ModEntities.WARDEN_GOLEM, WardenGolemRenderer::new);
		EntityRendererRegistry.<CreeperEntity>register(ModEntities.MAVI_CREEPER, MaviCreeperRenderer::new);
		EntityRendererRegistry.<CowEntity>register(ModEntities.WARDEN_INEK, WardenHayvanRenderers.Inek::new);
		EntityRendererRegistry.<PigEntity>register(ModEntities.WARDEN_DOMUZ, WardenHayvanRenderers.Domuz::new);
		EntityRendererRegistry.<SheepEntity>register(ModEntities.WARDEN_KOYUN, WardenHayvanRenderers.Koyun::new);
		EntityRendererRegistry.register(ModEntities.DISK, FlyingItemEntityRenderer::new);
		EntityRendererRegistry.register(ModEntities.WARDEN_OKU, WardenOkuRenderer::new);
		BlockRenderLayerMap.putBlock(ModBlocks.WARDEN_PORTALI, BlockRenderLayer.TRANSLUCENT);
	}
}
