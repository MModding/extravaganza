package com.mmodding.extravaganza.dispenser;

import com.mmodding.extravaganza.item.HeliumBalloonItem;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;

public record HeliumBalloonDispenseBehavior() implements DispenseBehavior {

	public static final HeliumBalloonDispenseBehavior INSTANCE = new HeliumBalloonDispenseBehavior();
	public static final MapCodec<HeliumBalloonDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

	@Override
	public DispenseResult execute(BlockSource source, ItemStack dispensed) {
		HeliumBalloonItem balloonItem = (HeliumBalloonItem) dispensed.getItem();
		source.level().addFreshEntity(
			balloonItem.createEntity(
				source.level(),
				source.center().relative(source.state().getValue(DispenserBlock.FACING), 1.0),
				dispensed,
				null
			)
		);
		dispensed.consume(1, null);
		return DispenseResult.success(dispensed);
	}

	@Override
	public MapCodec<? extends DispenseBehavior> codec() {
		return MAP_CODEC;
	}
}
