package com.mmodding.extravaganza.client.init;

import com.mmodding.extravaganza.client.block.entity.renderer.BallPitRegistrationTableBlockEntityRenderer;
import com.mmodding.extravaganza.client.entity.renderer.FestiveBallEntityRenderer;
import com.mmodding.extravaganza.client.entity.renderer.HeliumBalloonEntityRenderer;
import com.mmodding.extravaganza.client.entity.renderer.MerryGoRoundEntityRenderer;
import com.mmodding.extravaganza.init.ExtravaganzaBlockEntities;
import com.mmodding.extravaganza.init.ExtravaganzaBlocks;
import com.mmodding.extravaganza.init.ExtravaganzaEntities;
import com.mmodding.library.core.api.AdvancedContainer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.WritableRegistry;

public class ExtravaganzaRenderers {

	public static void register(AdvancedContainer mod) {
		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExtravaganzaBlocks.HEVEA_BRASILIENSIS.getBoatEntityType(), context -> new BoatRenderer(context, ExtravaganzaModelLayers.HEVEA_BRASILIENSIS_BOAT));
		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExtravaganzaBlocks.HEVEA_BRASILIENSIS.getChestBoatEntityType(), context -> new BoatRenderer(context, ExtravaganzaModelLayers.HEVEA_BRASILIENSIS_CHEST_BOAT));
		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExtravaganzaEntities.FESTIVE_BALL, FestiveBallEntityRenderer::new);
		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExtravaganzaEntities.HELIUM_BALLOON, HeliumBalloonEntityRenderer::new);
		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ExtravaganzaEntities.MERRY_GO_ROUND, MerryGoRoundEntityRenderer::new);
		BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?,?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ExtravaganzaBlockEntities.BALL_PIT_REGISTRATION_TABLE, ctx -> new BallPitRegistrationTableBlockEntityRenderer());
	}
}
