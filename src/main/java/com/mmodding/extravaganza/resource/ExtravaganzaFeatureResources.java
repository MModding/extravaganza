package com.mmodding.extravaganza.resource;

import com.mmodding.extravaganza.init.ExtravaganzaBlocks;
import com.mmodding.extravaganza.init.ExtravaganzaFeatures;
import com.mmodding.library.core.api.AdvancedContainer;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.AcaciaFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;

import java.util.Optional;

public class ExtravaganzaFeatureResources {

	public static void configure(AdvancedContainer mod, BootstrapContext<Feature> configuredFeatures) {
		configuredFeatures.register(ExtravaganzaFeatures.HEVEA_BRASILIENSIS, new TreeFeature.Builder(
			BlockStateProvider.holderOf(ExtravaganzaBlocks.HEVEA_BRASILIENSIS.getLog()),
			new ForkingTrunkPlacer(5, 2, 2),
			BlockStateProvider.holderOf(ExtravaganzaBlocks.HEVEA_BRASILIENSIS.getLeaves()),
			new AcaciaFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
			Optional.empty(),
			new TwoLayersFeatureSize(1, 0, 2),
			BlockStateProvider.holderOf(Blocks.DIRT)
		).build());
	}
}
