package com.mmodding.extravaganza.resource;

import com.mmodding.extravaganza.init.ExtravaganzaBlocks;
import com.mmodding.extravaganza.init.ExtravaganzaFeatures;
import com.mmodding.library.core.api.AdvancedContainer;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.SurfaceWaterDepthFilter;

public class ExtravaganzaPlacementResources {

	public static void configure(AdvancedContainer mod, BootstrapContext<PlacedFeature> placedFeatures) {
		PlacementUtils.register(
			placedFeatures,
			ExtravaganzaFeatures.HEVEA_BRASILIENSIS_CHECKED,
			placedFeatures.lookup(Registries.FEATURE).getOrThrow(ExtravaganzaFeatures.HEVEA_BRASILIENSIS),
			PlacementUtils.countExtra(0, 0.025f, 1),
			InSquarePlacement.spread(),
			SurfaceWaterDepthFilter.forMaxDepth(0),
			PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
			BiomeFilter.biome(),
			PlacementUtils.filteredByBlockSurvival(ExtravaganzaBlocks.HEVEA_BRASILIENSIS.getSapling())
		);
	}
}
